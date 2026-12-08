package kostku.repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import kostku.model.PengaduanPengelola;
import kostku.util.Koneksi;

public class PengaduanRepositoryPengelola implements PengaduanReader, PengaduanWriter {

    @Override
    public List<PengaduanPengelola> findAll(String statusFilter) throws SQLException {
        String sql = "SELECT id_pengaduan, kamar, deskripsi, jumlah_foto, tgl_diajukan, status "
                   + "FROM pengaduanPengelola "
                   + (statusFilter == null ? "" : "WHERE status=? ")
                   + "ORDER BY tgl_diajukan DESC, id_pengaduan DESC";
        List<PengaduanPengelola> hasil = new ArrayList<>();
        try (PreparedStatement ps = Koneksi.getConnection().prepareStatement(sql)) {
            if (statusFilter != null) ps.setString(1, statusFilter);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    hasil.add(new PengaduanPengelola(rs.getInt(1), rs.getString(2), rs.getString(3),
                            rs.getInt(4), rs.getDate(5), rs.getString(6)));
                }
            }
        }
        return hasil;
    }

    @Override
    public void updateStatus(int id, String statusBaru) throws SQLException {
        try (PreparedStatement ps = Koneksi.getConnection()
                .prepareStatement("UPDATE pengaduanPengelola SET status=? WHERE id_pengaduan=?")) {
            ps.setString(1, statusBaru);
            ps.setInt(2, id);
            ps.executeUpdate();
        }
    }
}
