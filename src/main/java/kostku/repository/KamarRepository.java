


// Interface sebagai kontrak pengelolaan data kamar.
// Mendefinisikan metode mengambil semua kamar,
// mencari kamar berdasarkan nomor, dan mengubah kamar.
// Mendukung OCP.

package kostku.repository;

import java.util.List;
import kostku.model.Kamar;

public interface KamarRepository {
    List<Kamar> getSemuaKamar() throws Exception;
    Kamar getKamarByNomor(String nomorKamar) throws Exception;
    boolean ubahKamar(Kamar kamar) throws Exception;
}
