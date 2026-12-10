package kostku.service;

import java.util.List;
import kostku.model.PindahKamar;
import kostku.repository.PindahKamarReader;
import kostku.repository.PindahKamarRepositoryPengelola;
import kostku.repository.PindahKamarWriter;
import kostku.util.Format;

public class PindahKamarServicePengelola {
    private final PindahKamarReader reader;
    private final PindahKamarWriter writer;

    public PindahKamarServicePengelola() {
        PindahKamarRepositoryPengelola repo = new PindahKamarRepositoryPengelola();
        this.reader = repo;
        this.writer = repo;
    }

    public List<PindahKamar> ambil(String statusFilter) throws Exception { return reader.ambilSemua(statusFilter); }
    public void setujui(int id, int idUserAdmin) throws Exception { writer.setujui(id, idUserAdmin); }
    public void tolak(int id, int idUserAdmin) throws Exception { writer.tolak(id, idUserAdmin); }

    public String formatTanggal(PindahKamar p) { return Format.tanggal(p.getTanggalPindah()); }

    public long hitungMenunggu(List<PindahKamar> daftar) {
        return daftar.stream().filter(p -> "Menunggu".equalsIgnoreCase(p.getStatus())).count();
    }
}
