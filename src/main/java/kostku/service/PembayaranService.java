package kostku.service;

import java.util.List;
import kostku.model.Pembayaran;
import kostku.repository.PembayaranReader;
import kostku.repository.PembayaranWriter;

public class PembayaranService {
    private final PembayaranReader reader;
    private final PembayaranWriter writer;

    public PembayaranService(PembayaranReader reader, PembayaranWriter writer) {
        this.reader = reader;
        this.writer = writer;
    }

    public List<Pembayaran> ambilTagihan(String statusFilter) throws Exception {
        return reader.findAll(statusFilter);
    }

    public void terima(int id) throws Exception {
        writer.updateStatus(id, "Lunas");
    }

    public void tolak(int id) throws Exception {
        writer.updateStatus(id, "Belum Dibayar");
    }

    public String formatRupiah(int angka) {
        return "Rp " + String.format("%,d", angka).replace(',', '.');
    }
}