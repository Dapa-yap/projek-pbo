# Perubahan integrasi Foreign Key KostKu

## File yang diperbarui
- `model/User.java`: menyimpan `idUser` dan `username` dari tabel `users`.
- `repository/UserRepository.java`: mengambil `id_user` saat login.
- `view/LoginForm.java`: meneruskan `id_user` ke halaman penghuni.
- `repository/PenghuniRepository.java`: membaca kamar melalui `penghuni.id_kamar`; saat menambah penghuni menghubungkan akun pada `users` berdasarkan nama yang unik dan role `penghuni`.
- `repository/PembayaranRepository.java`: daftar pembayaran admin memakai JOIN melalui `id_penghuni` dan `id_kamar`.
- `repository/PembayaranPenghuniRepository.java`: tagihan dan pengajuan pembayaran dibatasi berdasarkan `users.id_user` melalui relasi penghuni.
- `repository/PengaduanRepository.java`: membuat dan membaca pengaduan melalui `id_penghuni` dan `id_kamar`, dibatasi berdasarkan `id_user` yang login.
- `repository/PengaduanRepositoryPengelola.java`: membaca nomor kamar melalui `id_kamar`.
- Service dan form penghuni meneruskan `id_user` antarlayar. Tampilan GUI tidak dirombak.

## Langkah sebelum menjalankan
1. Backup database `kostku`.
2. Pastikan kolom FK berikut sudah ada: `penghuni.id_user`, `penghuni.id_kamar`, `pembayaran.id_penghuni`, `pembayaran.id_kamar`, `pengaduan.id_penghuni`, `pengaduan.id_kamar`, `pengaduanpengelola.id_kamar`, dan `survey.id_kamar`.
3. Jalankan `migrasi_fk_kostku.sql` melalui phpMyAdmin untuk mengisi FK pada data lama.
4. Periksa hasil query verifikasi di bagian akhir file SQL. Jangan lanjut jika masih ada data yang belum terhubung; periksa nama penghuni dan kode kamar yang tidak cocok.
5. Akun di tabel `users` dengan `role='penghuni'` harus sudah dibuat dan nama harus sama persis dengan nama yang dimasukkan di form Data Penghuni. Nama akun penghuni harus unik. Saat mengedit penghuni yang sudah ada, relasi `id_user` dipertahankan.
6. Pastikan konfigurasi `Koneksi.java` sesuai dengan MySQL lokal (saat ini `localhost:3306`, database `kostku`, user `root`, password kosong).
7. Buka project di NetBeans, lakukan Clean and Build, lalu jalankan `kostku.view.LoginForm`.

## Catatan penting
- Constructor lama berbasis nama tetap disediakan untuk preview/demo form. Alur login sebenarnya menggunakan constructor dengan `id_user`. Untuk uji data penghuni, masuk melalui LoginForm, bukan menjalankan form penghuni langsung.
- Data lama harus diisi FK terlebih dahulu. Query JOIN memang tidak akan menampilkan pembayaran/pengaduan yang `id_penghuni` atau `id_kamar`-nya masih NULL.
- Skrip migrasi mencocokkan data teks lama. Jika terdapat nama yang sama atau format kode kamar berbeda, cocokkan secara manual sebelum menjalankan UPDATE.
- Kompilasi seluruh source Java berhasil pada pemeriksaan lokal menggunakan stub sementara untuk dependency BCrypt. Maven dan database MySQL tidak tersedia di lingkungan pemeriksaan ini, jadi Clean and Build di NetBeans serta pengujian koneksi ke database tetap perlu dilakukan.
