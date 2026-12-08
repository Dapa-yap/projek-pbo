package kostku.repository;

import java.util.List;
import kostku.model.Penghuni;

public interface PenghuniReader {
    List<Penghuni> cari(String kataKunci) throws Exception; // "" = semua
}
