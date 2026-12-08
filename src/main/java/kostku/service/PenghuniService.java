package kostku.service;

import java.util.List;
import kostku.model.Penghuni;
import kostku.repository.PenghuniReader;

public class PenghuniService {
    private final PenghuniReader reader;

    public PenghuniService(PenghuniReader reader) {
        this.reader = reader;
    }

    public List<Penghuni> cari(String kataKunci) throws Exception {
        return reader.cari(kataKunci.trim());
    }
}
