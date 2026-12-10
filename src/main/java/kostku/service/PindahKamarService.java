package kostku.service;

import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import kostku.model.PindahKamar;
import kostku.repository.PindahKamarRepository;

public class PindahKamarService {
    private final PindahKamarRepository repository;
    public PindahKamarService(PindahKamarRepository repository) { this.repository = repository; }

    public String kamarSaatIni(int idUser) throws Exception { return repository.kamarSaatIni(idUser); }

    public List<String> kamarTujuan(int idUser) throws Exception {
        List<String> kosong = repository.kamarKosong();
        kosong.remove(repository.kamarSaatIni(idUser));
        return kosong;
    }

    /** tanggalTeks berformat yyyy-MM-dd. */
    public void ajukan(int idUser, String kodeTujuan, String tanggalTeks, String alasan) throws Exception {
        if (idUser <= 0) throw new IllegalArgumentException("Identitas akun tidak valid. Silakan login ulang.");
        if (kodeTujuan == null || kodeTujuan.isBlank()) throw new IllegalArgumentException("Pilih kamar tujuan.");
        if (alasan == null || alasan.isBlank()) throw new IllegalArgumentException("Alasan pindah wajib diisi.");
        if (alasan.trim().length() > 255) throw new IllegalArgumentException("Alasan maksimal 255 karakter.");
        LocalDate tanggal;
        try {
            tanggal = LocalDate.parse(tanggalTeks == null ? "" : tanggalTeks.trim());
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Format tanggal pindah harus yyyy-MM-dd, contoh 2026-12-31.");
        }
        if (tanggal.isBefore(LocalDate.now())) throw new IllegalArgumentException("Tanggal pindah tidak boleh sudah lewat.");
        if (kodeTujuan.equals(repository.kamarSaatIni(idUser)))
            throw new IllegalArgumentException("Kamar tujuan sama dengan kamar saat ini.");
        if (repository.adaPengajuanMenunggu(idUser))
            throw new IllegalArgumentException("Masih ada pengajuan yang menunggu persetujuan pengelola.");
        repository.tambah(idUser, kodeTujuan, Date.valueOf(tanggal), alasan.trim());
    }

    public List<PindahKamar> riwayat(int idUser) throws Exception { return repository.ambilMilikPenghuni(idUser); }
}
