package kostku.repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import kostku.model.Pembayaran;
import kostku.util.Koneksi;

public class PembayaranRepository implements PembayaranReader, PembayaranWriter {

    @Override
    public List<Pembayaran> findAll(String statusFilter) throws SQLException {
        String sql = "SELECT id_bayar, penghuni, kamar, periode, jumlah, jatuh_tempo, status "
                   + "FROM pembayaran "
                   + (statusFilter == null ? "" : "WHERE status=? ")
                   + "ORDER BY jatuh_tempo DESC, id_bayar";
        List<Pembayaran> hasil = new ArrayList<>();
        try (PreparedStatement ps = Koneksi.getConnection().prepareStatement(sql)) {
            if (statusFilter != null) ps.setString(1, statusFilter);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    hasil.add(new Pembayaran(
                        rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4),
                        rs.getInt(5), rs.getDate(6), rs.getString(7)));
                }
            }
        }
        return hasil;
    }

    @Override
    public void updateStatus(int id, String statusBaru) throws SQLException {
        String sql = "UPDATE pembayaran SET status=? WHERE id_bayar=?";
        try (PreparedStatement ps = Koneksi.getConnection().prepareStatement(sql)) {
            ps.setString(1, statusBaru);
            ps.setInt(2, id);
            ps.executeUpdate();
        }
    }
}