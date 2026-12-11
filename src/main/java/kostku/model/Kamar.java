



// Model untuk menyimpan informasi kamar,
// seperti ID, kode, lantai, tipe, ukuran,
// harga, status, dan fasilitas.


package kostku.model;

public class Kamar {
    private int id;
    private String nomorKamar;
    private int lantai;
    private String tipe;
    private String ukuran;
    private double harga;
    private String status;
    private String fasilitas;

    // Constructor
    public Kamar(int id, String nomorKamar, int lantai,
                 String tipe, String ukuran, double harga,
                 String status, String fasilitas) {
        this.id = id;
        this.nomorKamar = nomorKamar;
        this.lantai = lantai;
        this.tipe = tipe;
        this.ukuran = ukuran;
        this.harga = harga;
        this.status = status;
        this.fasilitas = fasilitas;
    }

    // Getter
    public int getId() {
        return id;
    }

    public String getNomorKamar() {
        return nomorKamar;
    }

    public int getLantai() {
        return lantai;
    }

    public String getTipe() {
        return tipe;
    }

    public String getUkuran() {
        return ukuran;
    }

    public double getHarga() {
        return harga;
    }

    public String getStatus() {
        return status;
    }

    public String getFasilitas() {
        return fasilitas;
    }

    // Setter
    public void setStatus(String status) {
        this.status = status;
    }
}
