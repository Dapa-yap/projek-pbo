package kostku.repository;

import kostku.model.Pengaduan;
import kostku.util.Koneksi;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PengaduanRepository {
    public void tambah(int idUser, String kategori, String judul, String deskripsi) throws SQLException {
        String sql = "INSERT INTO pengaduan (id_penghuni, id_kamar, nama_penghuni, nomor_kamar, "
                + "kategori, judul, deskripsi, tanggal_pengaduan, status) "
                + "SELECT h.id, h.id_kamar, h.nama, h.nomor_kamar, ?, ?, ?, CURDATE(), 'Menunggu' "
                + "FROM penghuni h WHERE h.id_user=? LIMIT 1";
        try (PreparedStatement ps = Koneksi.getConnection().prepareStatement(sql)) {
            ps.setString(1, kategori); ps.setString(2, judul); ps.setString(3, deskripsi); ps.setInt(4, idUser);
            if (ps.executeUpdate() == 0) throw new SQLException("Akun ini belum terhubung dengan data penghuni.");
        }
    }

    public List<Pengaduan> ambilMilikPenghuni(int idUser) throws SQLException {
        String sql = "SELECT a.id_pengaduan, h.nama AS nama_penghuni, k.kode AS nomor_kamar, "
                + "a.kategori, a.judul, a.deskripsi, a.tanggal_pengaduan, a.status, a.tanggapan "
                + "FROM pengaduan a JOIN penghuni h ON h.id=a.id_penghuni "
                + "JOIN kamar k ON k.id_kamar=a.id_kamar WHERE h.id_user=? "
                + "ORDER BY a.tanggal_pengaduan DESC, a.id_pengaduan DESC";
        List<Pengaduan> data = new ArrayList<>();
        try (PreparedStatement ps = Koneksi.getConnection().prepareStatement(sql)) {
            ps.setInt(1, idUser);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) data.add(new Pengaduan(rs.getInt("id_pengaduan"),
                        rs.getString("nama_penghuni"), rs.getString("nomor_kamar"), rs.getString("kategori"),
                        rs.getString("judul"), rs.getString("deskripsi"), rs.getDate("tanggal_pengaduan"),
                        rs.getString("status"), rs.getString("tanggapan")));
            }
        }
        return data;
    }
}
