
// Interface khusus untuk membaca dan mencari data penghuni.
// Memisahkan fungsi pembacaan data dari fungsi penulisan data.
// Menerapkan ISP (Interface Segregation Principle).

package kostku.repository;

import java.util.List;
import kostku.model.Penghuni;

public interface PenghuniReader {
    List<Penghuni> cari(String kataKunci) throws Exception; // "" = semua
}