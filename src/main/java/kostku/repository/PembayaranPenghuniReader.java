package kostku.repository;

import java.util.List;
import kostku.model.Pembayaran;

public interface PembayaranPenghuniReader {
    List<Pembayaran> findByPenghuni(String namaPenghuni, String statusFilter) throws Exception; // null = semua
}