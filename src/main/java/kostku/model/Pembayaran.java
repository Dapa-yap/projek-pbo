package kostku.model;

import java.sql.Date;

public class Pembayaran {
    private final int id;
    private final String penghuni, kamar, periode, status;
    private final int jumlah;
    private final Date jatuhTempo;

    public Pembayaran(int id, String penghuni, String kamar, String periode,
                      int jumlah, Date jatuhTempo, String status) {
        this.id = id; this.penghuni = penghuni; this.kamar = kamar;
        this.periode = periode; this.jumlah = jumlah;
        this.jatuhTempo = jatuhTempo; this.status = status;
    }
    public int getId() { return id; }
    public String getPenghuni() { return penghuni; }
    public String getKamar() { return kamar; }
    public String getPeriode() { return periode; }
    public int getJumlah() { return jumlah; }
    public Date getJatuhTempo() { return jatuhTempo; }
    public String getStatus() { return status; }
}