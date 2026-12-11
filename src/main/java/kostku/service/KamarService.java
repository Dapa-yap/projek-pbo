


// Mengatur proses bisnis Data Kamar.
// Mengambil data, mencari kamar, mengubah status,
// dan menghitung jumlah kamar berdasarkan status.
// Menggunakan interface KamarRepository.


package kostku.service;

import java.util.List;
import kostku.model.Kamar;
import kostku.model.StatusKamar;
import kostku.repository.KamarRepository;

public class KamarService {
    private final KamarRepository repo;

    public KamarService(KamarRepository repo) {
        this.repo = repo;
    }

    public List<Kamar> ambilSemua() throws Exception {
        return repo.getSemuaKamar();
    }

    public Kamar cari(String nomor) throws Exception {
        return repo.getKamarByNomor(nomor);
    }

    public boolean ubahStatus(Kamar kamar, StatusKamar status) throws Exception {
    String statusDatabase = switch (status) {
        case KOSONG -> "Kosong";
        case TERISI -> "Terisi";
        case BOOKING -> "Booking";
        case DIPERBAIKI -> "Diperbaiki";
    };

    kamar.setStatus(statusDatabase);
    return repo.ubahKamar(kamar);
}

    public long hitung(List<Kamar> daftar, StatusKamar status) {
        return daftar.stream().filter(k -> StatusKamar.dari(k.getStatus()) == status).count();
    }
}
