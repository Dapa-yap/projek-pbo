package kostku.service;

import kostku.model.Pengaduan;
import kostku.repository.PengaduanRepository;
import java.util.List;

public class PengaduanService {
    private final PengaduanRepository repository;
    public PengaduanService(PengaduanRepository repository) { this.repository = repository; }

    public void kirim(String nama, String kategori, String judul, String deskripsi) throws Exception {
        if (nama == null || nama.isBlank()) throw new IllegalArgumentException("Nama penghuni tidak valid.");
        if (kategori == null || kategori.isBlank()) throw new IllegalArgumentException("Pilih kategori pengaduan.");
        if (judul == null || judul.isBlank()) throw new IllegalArgumentException("Judul pengaduan wajib diisi.");
        if (deskripsi == null || deskripsi.isBlank()) throw new IllegalArgumentException("Deskripsi pengaduan wajib diisi.");
        if (judul.trim().length() > 120) throw new IllegalArgumentException("Judul maksimal 120 karakter.");
        repository.tambah(nama.trim(), kategori, judul.trim(), deskripsi.trim());
    }
    public List<Pengaduan> riwayat(String nama) throws Exception { return repository.ambilMilikPenghuni(nama); }
}
