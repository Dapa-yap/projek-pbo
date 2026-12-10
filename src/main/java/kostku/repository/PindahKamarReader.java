package kostku.repository;

import java.util.List;
import kostku.model.PindahKamar;

/** ISP: klien yang hanya menampilkan data cukup bergantung pada interface baca ini. */
public interface PindahKamarReader {
    List<PindahKamar> ambilSemua(String statusFilter) throws Exception; // null = semua
}
