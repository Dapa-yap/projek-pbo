package kostku.repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import kostku.model.Kamar;
import kostku.util.Koneksi;

public class KamarDAO implements KamarRepository {

    private static final String KOLOM = "SELECT id_kamar, kode, tipe, ukuran, harga, status FROM kamar";

    @Override
    public List<Kamar> getSemuaKamar() throws SQLException {
        List<Kamar> hasil = new ArrayList<>();
        try (PreparedStatement ps = Koneksi.getConnection().prepareStatement(KOLOM);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) hasil.add(baca(rs));
        }
        return hasil;
    }

    @Override
    public Kamar getKamarByNomor(String nomorKamar) throws SQLException {
        // A1 -> A-01
        String nomor = nomorKamar.substring(0, 1) + "-"
                + String.format("%02d", Integer.parseInt(nomorKamar.substring(1)));
        try (PreparedStatement ps = Koneksi.getConnection()
                .prepareStatement(KOLOM + " WHERE kode=?")) {
            ps.setString(1, nomor);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? baca(rs) : null;
            }
        }
    }

    @Override
    public boolean ubahKamar(Kamar kamar) throws SQLException {
        try (PreparedStatement ps = Koneksi.getConnection()
                .prepareStatement("UPDATE kamar SET status=? WHERE id_kamar=?")) {
            ps.setString(1, kamar.getStatus());
            ps.setInt(2, kamar.getId());
            return ps.executeUpdate() > 0;
        }
    }

    private Kamar baca(ResultSet rs) throws SQLException {
        return new Kamar(rs.getInt("id_kamar"), rs.getString("kode"), rs.getString("tipe"),
                rs.getString("ukuran"), rs.getDouble("harga"), rs.getString("status"));
    }
}
