package kostku.service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import kostku.model.Pembayaran;
import kostku.repository.PembayaranReader;
import kostku.repository.PembayaranRepository;
import kostku.util.Format;

/**
 * ISP: layar rincian hanya menampilkan data, jadi service ini hanya memegang
 * PembayaranReader (tanpa akses PembayaranWriter).
 */
public class RincianPembayaranService {
    private final PembayaranReader reader = new PembayaranRepository();

    /** Diurutkan per kamar, lalu jatuh tempo paling awal. */
    public List<Pembayaran> ambilRincian() throws Exception {
        return reader.findAll(null).stream()
                .sorted(Comparator.comparing(Pembayaran::getKamar)
                        .thenComparing(Pembayaran::getJatuhTempo))
                .collect(Collectors.toList());
    }

    /** Jumlah tagihan berstatus Belum Dibayar. */
    public long hitungBelumDibayar(List<Pembayaran> daftar) {
        return daftar.stream().filter(p -> "Belum Dibayar".equalsIgnoreCase(p.getStatus())).count();
    }

    public String formatRupiah(int jumlah) { return Format.rupiah(jumlah); }

    public String formatTanggal(Pembayaran p) { return Format.tanggal(p.getJatuhTempo()); }
}
