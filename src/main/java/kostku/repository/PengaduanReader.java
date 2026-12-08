package kostku.repository;

import java.util.List;
import kostku.model.PengaduanPengelola;

/** ISP: klien yang hanya menampilkan data cukup bergantung pada interface baca ini. */
public interface PengaduanReader {
    List<PengaduanPengelola> findAll(String statusFilter) throws Exception; // null = semua
}
