
package kostku.repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import kostku.model.Pengaduan;
import kostku.util.Koneksi;

public class PengaduanRepositoryPengelola implements PengaduanWriter {
    // Mengambil pengaduan yang dibuat oleh penghuni
    public List<Pengaduan> ambilSemua(String statusFilter)
            throws SQLException {

        String sql = "SELECT p.id_pengaduan, h.nama AS nama_penghuni, "
                + "k.kode AS nomor_kamar, p.kategori, p.judul, "
                + "p.deskripsi, p.tanggal_pengaduan, p.status, "
                + "p.tanggapan "
                + "FROM pengaduan p "
                + "JOIN penghuni h ON h.id = p.id_penghuni "
                + "JOIN kamar k ON k.id_kamar = p.id_kamar ";

        if (statusFilter != null) {
            sql += "WHERE p.status = ? ";
        }

        sql += "ORDER BY p.tanggal_pengaduan DESC, "
                + "p.id_pengaduan DESC";

        List<Pengaduan> hasil = new ArrayList<>();

        try (PreparedStatement ps = Koneksi.getConnection()
                .prepareStatement(sql)) {

            if (statusFilter != null) {
                ps.setString(1, statusFilter);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    hasil.add(new Pengaduan(
                            rs.getInt("id_pengaduan"),
                            rs.getString("nama_penghuni"),
                            rs.getString("nomor_kamar"),
                            rs.getString("kategori"),
                            rs.getString("judul"),
                            rs.getString("deskripsi"),
                            rs.getDate("tanggal_pengaduan"),
                            rs.getString("status"),
                            rs.getString("tanggapan")
                    ));
                }
            }
        }

        return hasil;
    }

    // Mengubah status dan tanggapan pengaduan
    public void updateStatus(
            int id,
            String statusBaru,
            String tanggapan,
            int idUserAdmin
    ) throws SQLException {

        String sql = "UPDATE pengaduan SET "
                + "status = ?, "
                + "tanggapan = ?, "
                + "id_user_tanggapan = ?, "
                + "tanggal_tanggapan = NOW() "
                + "WHERE id_pengaduan = ?";

        try (PreparedStatement ps = Koneksi.getConnection()
                .prepareStatement(sql)) {

            ps.setString(1, statusBaru);
            ps.setString(2, tanggapan);
            ps.setInt(3, idUserAdmin);
            ps.setInt(4, id);

            ps.executeUpdate();
        }
    }
}
