package kostku.repository;

import kostku.model.Pengaduan;
import kostku.util.Koneksi;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PengaduanRepository {
    public String ambilKamarPenghuni(String nama) throws SQLException {
        String sql = "SELECT nomor_kamar FROM penghuni WHERE nama = ? LIMIT 1";
        try (PreparedStatement ps = Koneksi.getConnection().prepareStatement(sql)) {
            ps.setString(1, nama);
            try (ResultSet rs = ps.executeQuery()) { return rs.next() ? rs.getString("nomor_kamar") : null; }
        }
    }

    public void tambah(String nama, String kategori, String judul, String deskripsi) throws SQLException {
        String kamar = ambilKamarPenghuni(nama);
        if (kamar == null) throw new SQLException("Data penghuni tidak ditemukan. Pastikan nama akun sama dengan data penghuni.");
        String sql = "INSERT INTO pengaduan (nama_penghuni, nomor_kamar, kategori, judul, deskripsi, tanggal_pengaduan, status) VALUES (?, ?, ?, ?, ?, CURDATE(), 'Menunggu')";
        try (PreparedStatement ps = Koneksi.getConnection().prepareStatement(sql)) {
            ps.setString(1, nama); ps.setString(2, kamar); ps.setString(3, kategori);
            ps.setString(4, judul); ps.setString(5, deskripsi); ps.executeUpdate();
        }
    }

    public List<Pengaduan> ambilMilikPenghuni(String nama) throws SQLException {
        String sql = "SELECT id_pengaduan,nama_penghuni,nomor_kamar,kategori,judul,deskripsi,tanggal_pengaduan,status,tanggapan FROM pengaduan WHERE nama_penghuni=? ORDER BY tanggal_pengaduan DESC,id_pengaduan DESC";
        List<Pengaduan> data = new ArrayList<>();
        try (PreparedStatement ps = Koneksi.getConnection().prepareStatement(sql)) {
            ps.setString(1, nama);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) data.add(new Pengaduan(rs.getInt("id_pengaduan"), rs.getString("nama_penghuni"),
                    rs.getString("nomor_kamar"), rs.getString("kategori"), rs.getString("judul"),
                    rs.getString("deskripsi"), rs.getDate("tanggal_pengaduan"), rs.getString("status"), rs.getString("tanggapan")));
            }
        }
        return data;
    }
}
