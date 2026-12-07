package kostku.repository;
import java.util.List;
import kostku.model.Pembayaran;

public interface PembayaranReader {
    List<Pembayaran> findAll(String statusFilter) throws Exception; // null = semua
}