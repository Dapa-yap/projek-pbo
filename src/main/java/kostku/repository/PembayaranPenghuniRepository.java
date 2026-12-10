package kostku.repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import kostku.model.Pembayaran;
import kostku.util.Koneksi;

public class PembayaranPenghuniRepository implements PembayaranPenghuniReader, PembayaranPenghuniWriter {
    @Override
    public List<Pembayaran> findByUserId(int idUser, String statusFilter) throws SQLException {
        String sql = "SELECT p.id_bayar, h.nama AS nama_penghuni, k.kode AS nomor_kamar, "
                + "p.periode, p.jumlah, p.jatuh_tempo, p.status "
                + "FROM pembayaran p JOIN penghuni h ON h.id=p.id_penghuni "
                + "JOIN kamar k ON k.id_kamar=p.id_kamar WHERE h.id_user=? "
                + (statusFilter == null ? "" : "AND p.status=? ")
                + "ORDER BY p.jatuh_tempo DESC, p.id_bayar DESC";
        List<Pembayaran> hasil = new ArrayList<>();
        try (PreparedStatement ps = Koneksi.getConnection().prepareStatement(sql)) {
            ps.setInt(1, idUser);
            if (statusFilter != null) ps.setString(2, statusFilter);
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
    public int ajukan(int idBayar, int idUser) throws SQLException {
        String sql = "UPDATE pembayaran p JOIN penghuni h ON h.id=p.id_penghuni "
                + "SET p.status='Menunggu' WHERE p.id_bayar=? AND h.id_user=? "
                + "AND p.status IN ('Belum Dibayar','Terlambat')";
        try (PreparedStatement ps = Koneksi.getConnection().prepareStatement(sql)) {
            ps.setInt(1, idBayar); ps.setInt(2, idUser);
            return ps.executeUpdate();
        }
    }
}
