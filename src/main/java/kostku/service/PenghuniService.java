


// Mengatur proses bisnis Data Penghuni.
// Menangani penyimpanan, pencarian, penghapusan,
// dan pengambilan data kamar yang tersedia.


package kostku.service;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import kostku.model.Kamar;
import kostku.model.Penghuni;
import kostku.model.StatusKamar;
import kostku.repository.KamarRepository;
import kostku.repository.PenghuniReader;
import kostku.repository.PenghuniWriter;

public class PenghuniService {
    private final PenghuniReader reader;
    private final PenghuniWriter writer;
    private final KamarRepository kamarRepo;

    public PenghuniService(PenghuniReader reader, PenghuniWriter writer, KamarRepository kamarRepo) {
        this.reader = reader;
        this.writer = writer;
        this.kamarRepo = kamarRepo;
    }

    public List<Penghuni> cari(String kataKunci) throws Exception {
        return reader.cari(kataKunci.trim());
    }

    /** Kamar yang bisa dipilih: belum ada penghuninya dan tidak diperbaiki. */
    public List<String> kamarTersedia() throws Exception {
        List<String> terpakai = new ArrayList<>();
        for (Penghuni p : reader.cari("")) terpakai.add(p.getNomorKamar());

        List<String> hasil = new ArrayList<>();
        for (Kamar k : kamarRepo.getSemuaKamar()) {
            StatusKamar s = StatusKamar.dari(k.getStatus());
            if (!terpakai.contains(k.getNomorKamar())
                    && (s == StatusKamar.KOSONG || s == StatusKamar.BOOKING)) {
                hasil.add(k.getNomorKamar());
            }
        }
        return hasil;
    }

    /** id = 0 berarti tambah baru. kamarLama = null kalau data baru. */
    public void simpan(int id, String nama, String kamar, String kamarLama,
                       String tanggal, String noHp) throws Exception {
        nama = nama.trim();
        noHp = noHp.trim();
        if (nama.isEmpty()) throw new IllegalArgumentException("Nama wajib diisi.");
        if (kamar == null) throw new IllegalArgumentException("Pilih kamar dulu.");
        if (!noHp.isEmpty() && !noHp.matches("\\+?[0-9]{8,15}")) {
            throw new IllegalArgumentException("No HP harus 8-15 angka.");
        }
        LocalDate tgl = null;
        if (!tanggal.trim().isEmpty()) {
            try {
                tgl = LocalDate.parse(tanggal.trim());
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Format tanggal: 2026-12-08");
            }
        }

        Penghuni p = new Penghuni(id, nama, kamar, null, tgl, noHp.isEmpty() ? null : noHp);
        if (id == 0) writer.tambah(p); else writer.ubah(p);

        if (!kamar.equals(kamarLama)) {
            ubahStatusKamar(kamar, StatusKamar.TERISI);
            if (kamarLama != null) ubahStatusKamar(kamarLama, StatusKamar.KOSONG);
        }
    }

    public void hapus(int id, String kamar) throws Exception {
        writer.hapus(id);
        ubahStatusKamar(kamar, StatusKamar.KOSONG);
    }

    private void ubahStatusKamar(String nomor, StatusKamar status) throws Exception {
        for (Kamar k : kamarRepo.getSemuaKamar()) {
            if (k.getNomorKamar().equals(nomor)) {
                // huruf awal besar, sesuai enum di database
                String s = status.name();
                k.setStatus(s.charAt(0) + s.substring(1).toLowerCase());
                kamarRepo.ubahKamar(k);
            }
        }
    }
}