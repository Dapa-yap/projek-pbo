package kostku.repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import kostku.model.Pembayaran;
import kostku.util.Koneksi;

public class PembayaranRepository implements PembayaranReader, PembayaranWriter {
    @Override
    public List<Pembayaran> findAll(String statusFilter) throws SQLException {
        String sql = "SELECT p.id_bayar, h.nama AS nama_penghuni, k.kode AS nomor_kamar, "
                + "p.periode, p.jumlah, p.jatuh_tempo, p.status FROM pembayaran p "
                + "JOIN penghuni h ON h.id=p.id_penghuni JOIN kamar k ON k.id_kamar=p.id_kamar "
                + (statusFilter == null ? "" : "WHERE p.status=? ")
                + "ORDER BY p.jatuh_tempo DESC, p.id_bayar";
        List<Pembayaran> hasil = new ArrayList<>();
        try (PreparedStatement ps = Koneksi.getConnection().prepareStatement(sql)) {
            if (statusFilter != null) ps.setString(1, statusFilter);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) hasil.add(new Pembayaran(rs.getInt("id_bayar"),
                        rs.getString("nama_penghuni"), rs.getString("nomor_kamar"),
                        rs.getString("periode"), rs.getInt("jumlah"),
                        rs.getDate("jatuh_tempo"), rs.getString("status")));
            }
        }
        return hasil;
    }

    @Override
    public void updateStatus(int id, String statusBaru) throws SQLException {
        try (PreparedStatement ps = Koneksi.getConnection().prepareStatement(
                "UPDATE pembayaran SET status=? WHERE id_bayar=?")) {
            ps.setString(1, statusBaru); ps.setInt(2, id); ps.executeUpdate();
        }
    }
}
