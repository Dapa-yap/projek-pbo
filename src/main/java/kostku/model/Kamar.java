/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package kostku.model;

public class Kamar {
    private int id;
    private String nomorKamar;
    private String tipe;
    private String ukuran;
    private double harga;
    private String status;

    // Constructor
    public Kamar(int id, String nomorKamar, String tipe,
                 String ukuran, double harga, String status) {
        this.id = id;
        this.nomorKamar = nomorKamar;
        this.tipe = tipe;
        this.ukuran = ukuran;
        this.harga = harga;
        this.status = status;
    }

    // Getter
    public int getId() {
        return id;
    }

    public String getNomorKamar() {
        return nomorKamar;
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

    // Setter
    public void setStatus(String status) {
        this.status = status;
    }
}
