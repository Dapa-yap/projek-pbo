




// Interface sebagai kontrak pengelolaan data penghuni.
// Mendefinisikan operasi yang digunakan untuk
// mengambil, mencari, menyimpan, dan menghapus data penghuni.


package kostku.repository;

// Import untuk menjalankan perintah SQL dan membaca hasil query
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;

// Import untuk mengubah tanggal database menjadi LocalDate
import java.time.LocalDate;

// Import untuk menampung daftar penghuni
import java.util.ArrayList;
import java.util.List;

// Import model Penghuni
import kostku.model.Penghuni;

// Import koneksi database KostKu
import kostku.util.Koneksi;

public class PenghuniRepository implements PenghuniReader, PenghuniWriter {

    // =====================================================
    // METHOD 1: MENCARI DAN MENAMPILKAN DATA PENGHUNI
    // =====================================================
    
    // Mengimplementasikan PenghuniReader untuk membaca dan mencari data penghuni.
    @Override
    public List<Penghuni> cari(String kataKunci) throws SQLException {

        // Mengambil data penghuni dan informasi kamar.
        // Hubungan tabel menggunakan nomor_kamar dan kode.
        String sql =
            "SELECT p.id, p.nama, p.nomor_kamar, " +
            "CONCAT('Lantai ', k.lantai, ' - ', k.tipe) AS keterangan, " +
            "p.tanggal_masuk, p.no_hp " +
            "FROM penghuni p " +
            "LEFT JOIN kamar k ON k.kode = p.nomor_kamar " +
            "WHERE p.nama LIKE ? " +
            "ORDER BY p.nomor_kamar";

        // List untuk menyimpan hasil pencarian
        List<Penghuni> hasil = new ArrayList<>();

        // Membuka koneksi dan menyiapkan query
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Mengisi kata kunci pencarian nama penghuni
            ps.setString(1, "%" + kataKunci + "%");

            // Menjalankan query
            try (ResultSet rs = ps.executeQuery()) {

                // Membaca hasil query satu per satu
                while (rs.next()) {

                    // Mengambil tanggal masuk dari database
                    Date tgl = rs.getDate("tanggal_masuk");

                    // Mengubah java.sql.Date menjadi LocalDate
                    LocalDate tanggal = (tgl == null)
                            ? null
                            : tgl.toLocalDate();

                    // Membuat objek Penghuni dari hasil database
                    Penghuni penghuni = new Penghuni(
                        rs.getInt("id"),
                        rs.getString("nama"),
                        rs.getString("nomor_kamar"),
                        rs.getString("keterangan"),
                        tanggal,
                        rs.getString("no_hp")
                    );

                    // Memasukkan penghuni ke dalam daftar hasil
                    hasil.add(penghuni);
                }
            }
        }

        // Mengembalikan daftar penghuni
        return hasil;
    }

    // =====================================================
    // METHOD 2: MENAMBAHKAN DATA PENGHUNI
    // =====================================================
    
   // Mengimplementasikan PenghuniWriter untuk menambah data penghuni.
    @Override
    public void tambah(Penghuni p) throws SQLException {

        // Query INSERT hanya menggunakan kolom yang tersedia
        // pada tabel penghuni.
        String sql =
            "INSERT INTO penghuni " +
            "(nama, nomor_kamar, tanggal_masuk, no_hp) " +
            "VALUES (?, ?, ?, ?)";

        // Membuka koneksi dan menyiapkan query
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Mengisi nama penghuni
            ps.setString(1, p.getNama());

            // Mengisi kode kamar yang dipilih
            ps.setString(2, p.getNomorKamar());

            // Mengisi tanggal masuk, boleh kosong
            if (p.getTanggalMasuk() == null) {
                ps.setNull(3, java.sql.Types.DATE);
            } else {
                ps.setDate(3, Date.valueOf(p.getTanggalMasuk()));
            }

            // Mengisi nomor HP, boleh kosong
            ps.setString(4, p.getNoHp());

            // Menjalankan perintah INSERT
            ps.executeUpdate();
        }
    }

    // =====================================================
    // METHOD 3: MENGUBAH DATA PENGHUNI
    // =====================================================
    
    // Mengimplementasikan PenghuniWriter untuk mengubah data penghuni.
    @Override
    public void ubah(Penghuni p) throws SQLException {

        // Memperbarui data penghuni berdasarkan ID
        String sql =
            "UPDATE penghuni SET " +
            "nama = ?, " +
            "nomor_kamar = ?, " +
            "tanggal_masuk = ?, " +
            "no_hp = ? " +
            "WHERE id = ?";

        // Membuka koneksi dan menyiapkan query
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Mengisi nama baru
            ps.setString(1, p.getNama());

            // Mengisi kode kamar baru
            ps.setString(2, p.getNomorKamar());

            // Mengisi tanggal masuk
            if (p.getTanggalMasuk() == null) {
                ps.setNull(3, java.sql.Types.DATE);
            } else {
                ps.setDate(3, Date.valueOf(p.getTanggalMasuk()));
            }

            // Mengisi nomor HP
            ps.setString(4, p.getNoHp());

            // Menentukan ID penghuni yang akan diubah
            ps.setInt(5, p.getId());

            // Menjalankan perintah UPDATE
            ps.executeUpdate();
        }
    }

    // =====================================================
    // METHOD 4: MENGHAPUS DATA PENGHUNI
    // =====================================================
    
    // Mengimplementasikan PenghuniWriter untuk menghapus data penghuni.
    @Override
    public void hapus(int id) throws SQLException {

        // Query untuk menghapus penghuni berdasarkan ID
        String sql = "DELETE FROM penghuni WHERE id = ?";

        // Membuka koneksi dan menyiapkan query
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Mengisi ID penghuni yang akan dihapus
            ps.setInt(1, id);

            // Menjalankan perintah DELETE
            ps.executeUpdate();
        }
    }
}
