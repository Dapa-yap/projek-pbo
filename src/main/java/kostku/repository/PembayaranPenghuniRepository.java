package kostku.repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import kostku.model.Pembayaran;
import kostku.util.Koneksi;

public class PembayaranPenghuniRepository
        implements PembayaranPenghuniReader, PembayaranPenghuniWriter {

    @Override
    public List<Pembayaran> findByPenghuni(String namaPenghuni, String statusFilter) throws SQLException {
        String sql = "SELECT id_bayar, penghuni, kamar, periode, jumlah, jatuh_tempo, status "
                   + "FROM pembayaran WHERE penghuni=? "
                   + (statusFilter == null ? "" : "AND status=? ")
                   + "ORDER BY jatuh_tempo DESC, id_bayar DESC";
        List<Pembayaran> hasil = new ArrayList<>();
        try (PreparedStatement ps = Koneksi.getConnection().prepareStatement(sql)) {
            ps.setString(1, namaPenghuni);
            if (statusFilter != null) ps.setString(2, statusFilter);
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
    public int ajukan(int idBayar, String namaPenghuni) throws SQLException {
        String sql = "UPDATE pembayaran SET status='Menunggu' "
                   + "WHERE id_bayar=? AND penghuni=? AND status IN ('Belum Dibayar','Terlambat')";
        try (PreparedStatement ps = Koneksi.getConnection().prepareStatement(sql)) {
            ps.setInt(1, idBayar);
            ps.setString(2, namaPenghuni);
            return ps.executeUpdate();
        }
    }
}