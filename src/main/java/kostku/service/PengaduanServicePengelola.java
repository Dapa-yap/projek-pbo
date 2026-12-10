
package kostku.service;

import java.util.List;
import kostku.model.Pengaduan;
import kostku.repository.PengaduanRepositoryPengelola;
import kostku.util.Format;

public class PengaduanServicePengelola {

    private final PengaduanRepositoryPengelola repo;

    public PengaduanServicePengelola() {
        this.repo = new PengaduanRepositoryPengelola();
    }

    // Mengambil semua pengaduan atau berdasarkan status
    public List<Pengaduan> ambilPengaduan(String statusFilter)
            throws Exception {
        return repo.ambilSemua(statusFilter);
    }

    // Mengubah status sekaligus memberikan tanggapan
    public void ubahStatus(
            int id,
            String statusBaru,
            String tanggapan,
            int idUserAdmin
    ) throws Exception {
        repo.updateStatus(id, statusBaru, tanggapan, idUserAdmin);
    }

    public String formatTanggal(Pengaduan p) {
        return Format.tanggal(p.getTanggal());
    }

    // Menghitung pengaduan yang belum selesai
    public long hitungBelumSelesai(List<Pengaduan> daftar) {
        return daftar.stream()
                .filter(p -> !"Selesai".equalsIgnoreCase(p.getStatus()))
                .count();
    }
}
