package kostku.repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import kostku.model.PindahKamar;
import kostku.util.Koneksi;

/** Sisi penghuni: mengajukan pindah dan melihat riwayat milik sendiri (dibatasi id_user). */
public class PindahKamarRepository {

    /** Kode kamar penghuni saat ini; null jika akun belum terhubung ke data penghuni. */
    public String kamarSaatIni(int idUser) throws SQLException {
        String sql = "SELECT k.kode FROM penghuni h JOIN kamar k ON k.id_kamar=h.id_kamar WHERE h.id_user=? LIMIT 1";
        try (PreparedStatement ps = Koneksi.getConnection().prepareStatement(sql)) {
            ps.setInt(1, idUser);
            try (ResultSet rs = ps.executeQuery()) { return rs.next() ? rs.getString(1) : null; }
        }
    }

    /** Kode kamar berstatus kosong, selain kamar yang sedang ditempati. */
    public List<String> kamarKosong() throws SQLException {
        List<String> hasil = new ArrayList<>();
        try (PreparedStatement ps = Koneksi.getConnection().prepareStatement(
                "SELECT kode FROM kamar WHERE LOWER(status)='kosong' ORDER BY kode");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) hasil.add(rs.getString(1));
        }
        return hasil;
    }

    public void tambah(int idUser, String kodeTujuan, Date tanggalPindah, String alasan) throws SQLException {
        String sql = "INSERT INTO pindah_kamar (id_penghuni, id_kamar_asal, id_kamar_tujuan, "
                + "tanggal_pindah, alasan, status, tanggal_diajukan) "
                + "SELECT h.id, h.id_kamar, t.id_kamar, ?, ?, 'Menunggu', CURDATE() "
                + "FROM penghuni h JOIN kamar t ON t.kode=? WHERE h.id_user=? LIMIT 1";
        try (PreparedStatement ps = Koneksi.getConnection().prepareStatement(sql)) {
            ps.setDate(1, tanggalPindah); ps.setString(2, alasan);
            ps.setString(3, kodeTujuan); ps.setInt(4, idUser);
            if (ps.executeUpdate() == 0)
                throw new SQLException("Akun ini belum terhubung dengan data penghuni atau kamar tujuan tidak ditemukan.");
        }
    }

    public boolean adaPengajuanMenunggu(int idUser) throws SQLException {
        String sql = "SELECT 1 FROM pindah_kamar p JOIN penghuni h ON h.id=p.id_penghuni "
                + "WHERE h.id_user=? AND p.status='Menunggu' LIMIT 1";
        try (PreparedStatement ps = Koneksi.getConnection().prepareStatement(sql)) {
            ps.setInt(1, idUser);
            try (ResultSet rs = ps.executeQuery()) { return rs.next(); }
        }
    }

    public List<PindahKamar> ambilMilikPenghuni(int idUser) throws SQLException {
        String sql = "SELECT p.id_pindah, h.nama, a.kode AS asal, t.kode AS tujuan, "
                + "p.tanggal_pindah, p.alasan, p.status "
                + "FROM pindah_kamar p JOIN penghuni h ON h.id=p.id_penghuni "
                + "JOIN kamar a ON a.id_kamar=p.id_kamar_asal "
                + "JOIN kamar t ON t.id_kamar=p.id_kamar_tujuan WHERE h.id_user=? "
                + "ORDER BY p.tanggal_diajukan DESC, p.id_pindah DESC";
        List<PindahKamar> data = new ArrayList<>();
        try (PreparedStatement ps = Koneksi.getConnection().prepareStatement(sql)) {
            ps.setInt(1, idUser);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) data.add(new PindahKamar(rs.getInt("id_pindah"), rs.getString("nama"),
                        rs.getString("asal"), rs.getString("tujuan"), rs.getDate("tanggal_pindah"),
                        rs.getString("alasan"), rs.getString("status")));
            }
        }
        return data;
    }
}
