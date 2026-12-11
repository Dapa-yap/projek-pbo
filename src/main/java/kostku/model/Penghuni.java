

// Model untuk menyimpan informasi penghuni,
// seperti ID, nama, nomor kamar, tanggal masuk,
// dan nomor HP.

package kostku.model;

import java.time.LocalDate;

public class Penghuni {
    private final int id;
    private final int idUser;
    private final int idKamar;
    private final String nama, nomorKamar, keterangan, noHp;
    private final LocalDate tanggalMasuk;

    public Penghuni(int id, int idUser, int idKamar, String nama, String nomorKamar,
                    String keterangan, LocalDate tanggalMasuk, String noHp) {
        this.id = id; this.idUser = idUser; this.idKamar = idKamar;
        this.nama = nama; this.nomorKamar = nomorKamar; this.keterangan = keterangan;
        this.tanggalMasuk = tanggalMasuk; this.noHp = noHp;
    }

    /** Kompatibilitas dengan pemanggilan lama; ID relasi diisi repository. */
    public Penghuni(int id, String nama, String nomorKamar, String keterangan,
                    LocalDate tanggalMasuk, String noHp) {
        this(id, 0, 0, nama, nomorKamar, keterangan, tanggalMasuk, noHp);
    }

    public int getId() { return id; }
    public int getIdUser() { return idUser; }
    public int getIdKamar() { return idKamar; }
    public String getNama() { return nama; }
    public String getNomorKamar() { return nomorKamar; }
    public String getKeterangan() { return keterangan; }
    public LocalDate getTanggalMasuk() { return tanggalMasuk; }
    public String getNoHp() { return noHp; }
}
