


// Implementasi KamarRepository untuk database MySQL.
// Menjalankan query SQL untuk mengambil, mencari,
// dan memperbarui status kamar.

// Mengakses data kamar dari database MySQL.
// Digunakan untuk mendapatkan daftar kamar
// yang tersedia bagi penghuni.


package kostku.repository;

// Import untuk koneksi dan pengolahan database
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

// Import untuk membuat dan menampung daftar kamar
import java.util.ArrayList;
import java.util.List;

// Import model Kamar
import kostku.model.Kamar;

// Import koneksi database KostKu
import kostku.util.Koneksi;

public class KamarDAO implements KamarRepository {

    // Query untuk mengambil seluruh data kamar
    // Nama kolom disesuaikan dengan tabel kamar di database
    private static final String SQL_KAMAR =
         "SELECT id_kamar, kode, lantai, tipe, ukuran, harga, status, fasilitas FROM kamar";

    // =====================================================
    // METHOD 1: MENGAMBIL SELURUH DATA KAMAR
    // =====================================================
    @Override
    public List<Kamar> getSemuaKamar() throws SQLException {

        // Menyiapkan list untuk menampung data kamar
        List<Kamar> daftarKamar = new ArrayList<>();

        // Membuat koneksi dan menjalankan query
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_KAMAR);
             ResultSet rs = ps.executeQuery()) {

            // Membaca data satu per satu dari database
            while (rs.next()) {

                // Mengubah data database menjadi objek Kamar
                Kamar kamar = new Kamar(
    rs.getInt("id_kamar"),
    rs.getString("kode"),
    rs.getInt("lantai"),
    rs.getString("tipe"),
    rs.getString("ukuran"),
    rs.getDouble("harga"),
    rs.getString("status"),
    rs.getString("fasilitas")
);

                // Menambahkan objek kamar ke dalam daftar
                daftarKamar.add(kamar);
            }
        }

        // Mengembalikan seluruh data kamar
        return daftarKamar;
    }

    // =====================================================
    // METHOD 2: MENCARI KAMAR BERDASARKAN KODE
    // =====================================================
    @Override
    public Kamar getKamarByNomor(String nomorKamar) throws SQLException {

        // Query untuk mencari kamar berdasarkan kode kamar
        String sql = SQL_KAMAR + " WHERE kode = ?";

        // Membuat koneksi dan menyiapkan query
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Mengisi parameter kode kamar
            ps.setString(1, nomorKamar);

            // Menjalankan query dan membaca hasilnya
            try (ResultSet rs = ps.executeQuery()) {

                // Jika kamar ditemukan
                if (rs.next()) {

                    // Mengembalikan data kamar sebagai objek Kamar
                    return new Kamar(
    rs.getInt("id_kamar"),
    rs.getString("kode"),
    rs.getInt("lantai"),
    rs.getString("tipe"),
    rs.getString("ukuran"),
    rs.getDouble("harga"),
    rs.getString("status"),
    rs.getString("fasilitas")
);
                }
            }
        }

        // Mengembalikan null jika kamar tidak ditemukan
        return null;
    }

    // =====================================================
    // METHOD 3: MENGUBAH STATUS KAMAR
    // =====================================================
    @Override
    public boolean ubahKamar(Kamar kamar) throws SQLException {

        // Query untuk memperbarui status kamar berdasarkan ID
        String sql = "UPDATE kamar SET status = ? WHERE id_kamar = ?";

        // Membuat koneksi dan menyiapkan query
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Mengisi status kamar yang baru
            ps.setString(1, kamar.getStatus());

            // Menentukan kamar yang akan diperbarui
            ps.setInt(2, kamar.getId());

            // Menjalankan update dan mengecek hasilnya
            int hasil = ps.executeUpdate();

            // True jika ada data yang berhasil diperbarui
            return hasil > 0;
        }
    }
}
