package kostku.service;

import java.util.List;
import kostku.model.Pembayaran;
import kostku.repository.PembayaranPenghuniReader;
import kostku.repository.PembayaranPenghuniWriter;

public class PembayaranPenghuniService {
    private final PembayaranPenghuniReader reader;
    private final PembayaranPenghuniWriter writer;

    public PembayaranPenghuniService(PembayaranPenghuniReader reader,
                                     PembayaranPenghuniWriter writer) {
        this.reader = reader;
        this.writer = writer;
    }

    public List<Pembayaran> ambilTagihan(int idUser, String statusFilter) throws Exception {
        return reader.findByUserId(idUser, statusFilter);
    }

    // Aturan bisnis: hanya Belum Dibayar / Terlambat yang boleh diajukan
    public boolean bisaDiajukan(String status) {
        return "Belum Dibayar".equalsIgnoreCase(status) || "Terlambat".equalsIgnoreCase(status);
    }

    // true = berhasil, false = tagihan tidak bisa diajukan
    public boolean ajukan(int idBayar, int idUser) throws Exception {
        return writer.ajukan(idBayar, idUser) > 0;
    }

    public String formatRupiah(int angka) {
        return "Rp " + String.format("%,d", angka).replace(',', '.');
    }
}