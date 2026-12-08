package kostku.model;

import java.util.Date;

public class Penghuni {
    private final String nama, nomorKamar, tipe, noHp;
    private final Date tanggalMasuk;

    public Penghuni(String nama, String nomorKamar, String tipe, Date tanggalMasuk, String noHp) {
        this.nama = nama;
        this.nomorKamar = nomorKamar;
        this.tipe = tipe;
        this.tanggalMasuk = tanggalMasuk;
        this.noHp = noHp;
    }
    public String getNama() { return nama; }
    public String getNomorKamar() { return nomorKamar; }
    public String getTipe() { return tipe; }
    public Date getTanggalMasuk() { return tanggalMasuk; }
    public String getNoHp() { return noHp; }
}
