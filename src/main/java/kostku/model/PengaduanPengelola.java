package kostku.model;

import java.sql.Date;

public class PengaduanPengelola {
    private final int id;
    private final String kamar, deskripsi, status;
    private final int jumlahFoto;
    private final Date tanggalDiajukan;

    public PengaduanPengelola(int id, String kamar, String deskripsi, int jumlahFoto,
                     Date tanggalDiajukan, String status) {
        this.id = id;
        this.kamar = kamar;
        this.deskripsi = deskripsi;
        this.jumlahFoto = jumlahFoto;
        this.tanggalDiajukan = tanggalDiajukan;
        this.status = status;
    }

    public int getId() { return id; }
    public String getKamar() { return kamar; }
    public String getDeskripsi() { return deskripsi; }
    public int getJumlahFoto() { return jumlahFoto; }
    public Date getTanggalDiajukan() { return tanggalDiajukan; }
    public String getStatus() { return status; }
}
