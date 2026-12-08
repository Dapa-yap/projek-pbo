package kostku.repository;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import kostku.model.Penghuni;
import kostku.util.Koneksi;

public class PenghuniRepository implements PenghuniReader, PenghuniWriter {

    @Override
    public List<Penghuni> cari(String kataKunci) throws SQLException {
        String sql = "SELECT p.id, p.nama, p.nomor_kamar, "
                   + "CONCAT('Lantai ', k.lantai, ' - ', k.tipe), p.tanggal_masuk, p.no_hp "
                   + "FROM penghuni p LEFT JOIN kamar k ON k.kode = p.nomor_kamar "
                   + "WHERE p.nama LIKE ? ORDER BY p.nomor_kamar";
        List<Penghuni> hasil = new ArrayList<>();
        try (PreparedStatement ps = Koneksi.getConnection().prepareStatement(sql)) {
            ps.setString(1, "%" + kataKunci + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Date tgl = rs.getDate(5);
                    LocalDate tanggal = tgl == null ? null : tgl.toLocalDate();
                    hasil.add(new Penghuni(rs.getInt(1), rs.getString(2), rs.getString(3),
                            rs.getString(4), tanggal, rs.getString(6)));
                }
            }
        }
        return hasil;
    }

    @Override
    public void tambah(Penghuni p) throws SQLException {
        String sql = "INSERT INTO penghuni (nama, nomor_kamar, tanggal_masuk, no_hp) VALUES (?,?,?,?)";
        try (PreparedStatement ps = Koneksi.getConnection().prepareStatement(sql)) {
            isi(ps, p);
            ps.executeUpdate();
        }
    }

    @Override
    public void ubah(Penghuni p) throws SQLException {
        String sql = "UPDATE penghuni SET nama=?, nomor_kamar=?, tanggal_masuk=?, no_hp=? WHERE id=?";
        try (PreparedStatement ps = Koneksi.getConnection().prepareStatement(sql)) {
            isi(ps, p);
            ps.setInt(5, p.getId());
            ps.executeUpdate();
        }
    }

    @Override
    public void hapus(int id) throws SQLException {
        try (PreparedStatement ps = Koneksi.getConnection()
                .prepareStatement("DELETE FROM penghuni WHERE id=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    private void isi(PreparedStatement ps, Penghuni p) throws SQLException {
        ps.setString(1, p.getNama());
        ps.setString(2, p.getNomorKamar());
        ps.setDate(3, p.getTanggalMasuk() == null ? null : Date.valueOf(p.getTanggalMasuk()));
        ps.setString(4, p.getNoHp());
    }
}