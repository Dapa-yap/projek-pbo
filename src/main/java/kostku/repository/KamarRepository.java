package kostku.repository;

import java.util.List;
import kostku.model.Kamar;

public interface KamarRepository {
    List<Kamar> getSemuaKamar() throws Exception;
    Kamar getKamarByNomor(String nomorKamar) throws Exception;
    boolean ubahKamar(Kamar kamar) throws Exception;
}
