package kostku.service;

import java.util.List;
import kostku.model.PengaduanPengelola;
import kostku.model.StatusPengaduan;
import kostku.repository.PengaduanReader;
import kostku.repository.PengaduanRepositoryPengelola;
import kostku.repository.PengaduanWriter;
import kostku.util.Format;

/** ISP: baca dan tulis dipegang lewat interface terpisah (Reader / Writer). */
public class PengaduanServicePengelola {
    private final PengaduanReader reader;
    private final PengaduanWriter writer;

    public PengaduanServicePengelola() {
        PengaduanRepositoryPengelola repo = new PengaduanRepositoryPengelola();
        this.reader = repo;
        this.writer = repo;
    }

    /** filter null = semua status */
    public List<PengaduanPengelola> ambilPengaduan(StatusPengaduan filter) throws Exception {
        return reader.findAll(filter == null ? null : filter.getLabel());
    }

    public void ubahStatus(int id, StatusPengaduan statusBaru) throws Exception {
        writer.updateStatus(id, statusBaru.getLabel());
    }

    public String labelFoto(int jumlah) {
        return jumlah <= 0 ? "Tanpa foto" : jumlah + " foto";
    }

    public String formatTanggal(PengaduanPengelola p) {
        return Format.tanggal(p.getTanggalDiajukan());
    }

    /** Jumlah pengaduan yang belum Selesai. */
    public long hitungBelumSelesai(List<PengaduanPengelola> daftar) {
        return daftar.stream()
                .filter(p -> StatusPengaduan.dari(p.getStatus()) != StatusPengaduan.SELESAI)
                .count();
    }
}
