package kostku.repository;

public interface PembayaranPenghuniWriter {
    int ajukan(int idBayar, int idUser) throws Exception;
}
