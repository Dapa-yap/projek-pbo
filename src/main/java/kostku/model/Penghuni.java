package kostku.model;

import java.time.LocalDate;

public class Penghuni {
    private final int id;                 // 0 = data baru
    private final String nama, nomorKamar, keterangan, noHp;
    private final LocalDate tanggalMasuk; // boleh null

    public Penghuni(int id, String nama, String nomorKamar, String keterangan,
                    LocalDate tanggalMasuk, String noHp) {
        this.id = id;
        this.nama = nama;
        this.nomorKamar = nomorKamar;
        this.keterangan = keterangan;
        this.tanggalMasuk = tanggalMasuk;
        this.noHp = noHp;
    }
    public int getId() { return id; }
    public String getNama() { return nama; }
    public String getNomorKamar() { return nomorKamar; }
    public String getKeterangan() { return keterangan; }
    public LocalDate getTanggalMasuk() { return tanggalMasuk; }
    public String getNoHp() { return noHp; }
}