package kostku.repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import kostku.model.PindahKamar;
import kostku.util.Koneksi;

/** Sisi pengelola: melihat semua pengajuan, menyetujui (memindahkan penghuni) atau menolak. */
public class PindahKamarRepositoryPengelola implements PindahKamarReader, PindahKamarWriter {

    @Override
    public List<PindahKamar> ambilSemua(String statusFilter) throws SQLException {
        String sql = "SELECT p.id_pindah, h.nama, a.kode AS asal, t.kode AS tujuan, "
                + "p.tanggal_pindah, p.alasan, p.status "
                + "FROM pindah_kamar p JOIN penghuni h ON h.id=p.id_penghuni "
                + "JOIN kamar a ON a.id_kamar=p.id_kamar_asal "
                + "JOIN kamar t ON t.id_kamar=p.id_kamar_tujuan ";
        if (statusFilter != null) sql += "WHERE p.status=? ";
        sql += "ORDER BY p.tanggal_pindah DESC, p.id_pindah DESC";
        List<PindahKamar> hasil = new ArrayList<>();
        try (PreparedStatement ps = Koneksi.getConnection().prepareStatement(sql)) {
            if (statusFilter != null) ps.setString(1, statusFilter);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) hasil.add(new PindahKamar(rs.getInt("id_pindah"), rs.getString("nama"),
                        rs.getString("asal"), rs.getString("tujuan"), rs.getDate("tanggal_pindah"),
                        rs.getString("alasan"), rs.getString("status")));
            }
        }
        return hasil;
    }

    /** Satu transaksi: penghuni pindah, kamar asal jadi kosong, kamar tujuan jadi terisi. */
    @Override
    public void setujui(int idPindah, int idUserAdmin) throws SQLException {
        Connection c = Koneksi.getConnection();
        boolean autoAwal = c.getAutoCommit();
        c.setAutoCommit(false);
        try {
            int idPenghuni, idAsal, idTujuan;
            String kodeTujuan;
            try (PreparedStatement ps = c.prepareStatement(
                    "SELECT p.id_penghuni, p.id_kamar_asal, p.id_kamar_tujuan, t.kode "
                    + "FROM pindah_kamar p JOIN kamar t ON t.id_kamar=p.id_kamar_tujuan "
                    + "WHERE p.id_pindah=? AND p.status='Menunggu' FOR UPDATE")) {
                ps.setInt(1, idPindah);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) throw new SQLException("Pengajuan tidak ditemukan atau sudah diproses.");
                    idPenghuni = rs.getInt(1); idAsal = rs.getInt(2); idTujuan = rs.getInt(3);
                    kodeTujuan = rs.getString(4);
                }
            }
            try (PreparedStatement ps = c.prepareStatement(
                    "SELECT status FROM kamar WHERE id_kamar=? FOR UPDATE")) {
                ps.setInt(1, idTujuan);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next() || !"kosong".equalsIgnoreCase(rs.getString(1)))
                        throw new SQLException("Kamar " + kodeTujuan + " sudah tidak kosong.");
                }
            }
            jalankan(c, "UPDATE penghuni SET id_kamar=?, nomor_kamar=? WHERE id=?", idTujuan, kodeTujuan, idPenghuni);
            jalankan(c, "UPDATE kamar SET status='kosong' WHERE id_kamar=?", idAsal);
            jalankan(c, "UPDATE kamar SET status='terisi' WHERE id_kamar=?", idTujuan);
            jalankan(c, "UPDATE pindah_kamar SET status='Selesai', id_user_proses=?, tanggal_proses=NOW() "
                    + "WHERE id_pindah=?", idUserAdmin, idPindah);
            c.commit();
        } catch (SQLException | RuntimeException e) {
            c.rollback();
            throw e;
        } finally {
            c.setAutoCommit(autoAwal);
        }
    }

    @Override
    public void tolak(int idPindah, int idUserAdmin) throws SQLException {
        String sql = "UPDATE pindah_kamar SET status='Ditolak', id_user_proses=?, tanggal_proses=NOW() "
                + "WHERE id_pindah=? AND status='Menunggu'";
        try (PreparedStatement ps = Koneksi.getConnection().prepareStatement(sql)) {
            ps.setInt(1, idUserAdmin); ps.setInt(2, idPindah);
            if (ps.executeUpdate() == 0) throw new SQLException("Pengajuan tidak ditemukan atau sudah diproses.");
        }
    }

    private void jalankan(Connection c, String sql, Object... p) throws SQLException {
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            for (int i = 0; i < p.length; i++) ps.setObject(i + 1, p[i]);
            ps.executeUpdate();
        }
    }
}
