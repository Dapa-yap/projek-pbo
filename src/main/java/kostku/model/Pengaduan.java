package kostku.model;

import java.sql.Date;

public class Pengaduan {
    private final int id;
    private final String nama, kamar, kategori, judul, deskripsi, status, tanggapan;
    private final Date tanggal;

    public Pengaduan(int id, String nama, String kamar, String kategori, String judul,
                     String deskripsi, Date tanggal, String status, String tanggapan) {
        this.id = id; this.nama = nama; this.kamar = kamar; this.kategori = kategori;
        this.judul = judul; this.deskripsi = deskripsi; this.tanggal = tanggal;
        this.status = status; this.tanggapan = tanggapan;
    }
    public int getId() { return id; }
    public String getNama() { return nama; }
    public String getKamar() { return kamar; }
    public String getKategori() { return kategori; }
    public String getJudul() { return judul; }
    public String getDeskripsi() { return deskripsi; }
    public Date getTanggal() { return tanggal; }
    public String getStatus() { return status; }
    public String getTanggapan() { return tanggapan; }
}
