package kostku.repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import kostku.model.Penghuni;
import kostku.util.Koneksi;

public class PenghuniRepository implements PenghuniReader {

    @Override
    public List<Penghuni> cari(String kataKunci) throws SQLException {
        String sql = "SELECT p.nama, p.nomor_kamar, CONCAT('Lantai ', k.lantai, ' - ', k.tipe), p.tanggal_masuk, p.no_hp "
                   + "FROM penghuni p LEFT JOIN kamar k ON k.kode = p.nomor_kamar "
                   + "WHERE p.nama LIKE ? ORDER BY p.nomor_kamar";
        List<Penghuni> hasil = new ArrayList<>();
        try (PreparedStatement ps = Koneksi.getConnection().prepareStatement(sql)) {
            ps.setString(1, "%" + kataKunci + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    hasil.add(new Penghuni(rs.getString(1), rs.getString(2), rs.getString(3),
                            rs.getDate(4), rs.getString(5)));
                }
            }
        }
        return hasil;
    }
}
