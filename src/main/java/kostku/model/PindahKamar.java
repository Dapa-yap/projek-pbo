package kostku.model;

import java.sql.Date;

/** Satu pengajuan pindah kamar milik penghuni. */
public class PindahKamar {
    private final int id;
    private final String penghuni, kamarAsal, kamarTujuan, alasan, status;
    private final Date tanggalPindah;

    public PindahKamar(int id, String penghuni, String kamarAsal, String kamarTujuan,
                       Date tanggalPindah, String alasan, String status) {
        this.id = id; this.penghuni = penghuni; this.kamarAsal = kamarAsal;
        this.kamarTujuan = kamarTujuan; this.tanggalPindah = tanggalPindah;
        this.alasan = alasan; this.status = status;
    }
    public int getId() { return id; }
    public String getPenghuni() { return penghuni; }
    public String getKamarAsal() { return kamarAsal; }
    public String getKamarTujuan() { return kamarTujuan; }
    public Date getTanggalPindah() { return tanggalPindah; }
    public String getAlasan() { return alasan; }
    public String getStatus() { return status; }
}
