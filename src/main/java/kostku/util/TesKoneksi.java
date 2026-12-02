package kostku.util;

public class TesKoneksi {
    public static void main(String[] args) {
        try {
            Koneksi.getConnection();
            System.out.println("Koneksi berhasil!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}