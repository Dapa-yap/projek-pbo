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
        String sql = "SELECT p.id, COALESCE(p.id_user,0) AS id_user, COALESCE(p.id_kamar,0) AS id_kamar, "
                + "p.nama, p.nomor_kamar, CONCAT('Lantai ', k.lantai, ' - ', k.tipe) AS keterangan, "
                + "p.tanggal_masuk, p.no_hp FROM penghuni p "
                + "LEFT JOIN kamar k ON k.id_kamar=p.id_kamar "
                + "WHERE p.nama LIKE ? ORDER BY p.nomor_kamar";
        List<Penghuni> hasil = new ArrayList<>();
        try (PreparedStatement ps = Koneksi.getConnection().prepareStatement(sql)) {
            ps.setString(1, "%" + kataKunci + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Date tgl = rs.getDate("tanggal_masuk");
                    LocalDate tanggal = tgl == null ? null : tgl.toLocalDate();
                    hasil.add(new Penghuni(rs.getInt("id"), rs.getInt("id_user"),
                            rs.getInt("id_kamar"), rs.getString("nama"), rs.getString("nomor_kamar"),
                            rs.getString("keterangan"), tanggal, rs.getString("no_hp")));
                }
            }
        }
        return hasil;
    }

    @Override
    public void tambah(Penghuni p) throws SQLException {
        int idUser = cariIdUserUnik(p.getNama());
        int idKamar = cariIdKamar(p.getNomorKamar());
        String sql = "INSERT INTO penghuni (id_user, id_kamar, nama, nomor_kamar, tanggal_masuk, no_hp) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = Koneksi.getConnection().prepareStatement(sql)) {
            ps.setInt(1, idUser); ps.setInt(2, idKamar);
            ps.setString(3, p.getNama()); ps.setString(4, p.getNomorKamar());
            ps.setDate(5, p.getTanggalMasuk() == null ? null : Date.valueOf(p.getTanggalMasuk()));
            ps.setString(6, p.getNoHp());
            ps.executeUpdate();
        }
    }

    @Override
    public void ubah(Penghuni p) throws SQLException {
        int idUser = cariIdUserUnik(p.getNama());
        int idKamar = cariIdKamar(p.getNomorKamar());
        String sql = "UPDATE penghuni SET id_kamar=?, nama=?, nomor_kamar=?, "
                + "tanggal_masuk=?, no_hp=? WHERE id=?";
        try (PreparedStatement ps = Koneksi.getConnection().prepareStatement(sql)) {
            ps.setInt(1, idKamar);
            ps.setString(2, p.getNama()); ps.setString(3, p.getNomorKamar());
            ps.setDate(4, p.getTanggalMasuk() == null ? null : Date.valueOf(p.getTanggalMasuk()));
            ps.setString(5, p.getNoHp()); ps.setInt(6, p.getId());
            ps.executeUpdate();
        }
    }

    private int cariIdUserUnik(String nama) throws SQLException {
        String sql = "SELECT id_user FROM users WHERE nama=? AND role='penghuni'";
        try (PreparedStatement ps = Koneksi.getConnection().prepareStatement(sql)) {
            ps.setString(1, nama);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) throw new SQLException("Akun penghuni dengan nama tersebut belum dibuat di tabel users.");
                int id = rs.getInt("id_user");
                if (rs.next()) throw new SQLException("Ada lebih dari satu akun penghuni dengan nama sama. Gunakan nama unik atau hubungkan berdasarkan username.");
                return id;
            }
        }
    }

    private int cariIdKamar(String kode) throws SQLException {
        try (PreparedStatement ps = Koneksi.getConnection().prepareStatement(
                "SELECT id_kamar FROM kamar WHERE kode=?")) {
            ps.setString(1, kode);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) throw new SQLException("Kamar " + kode + " tidak ditemukan.");
                return rs.getInt("id_kamar");
            }
        }
    }

    @Override
    public void hapus(int id) throws SQLException {
        try (PreparedStatement ps = Koneksi.getConnection().prepareStatement("DELETE FROM penghuni WHERE id=?")) {
            ps.setInt(1, id); ps.executeUpdate();
        }
    }

}
