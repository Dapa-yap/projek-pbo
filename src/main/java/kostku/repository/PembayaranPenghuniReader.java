package kostku.repository;

import java.util.List;
import kostku.model.Pembayaran;

public interface PembayaranPenghuniReader {
    List<Pembayaran> findByUserId(int idUser, String statusFilter) throws Exception;
}
