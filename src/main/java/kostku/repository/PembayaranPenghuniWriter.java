package kostku.repository;

public interface PembayaranPenghuniWriter {
    int ajukan(int idBayar, String namaPenghuni) throws Exception; // return jumlah baris berubah
}