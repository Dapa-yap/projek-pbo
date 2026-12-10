package kostku.view;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import java.util.function.Function;
import javax.swing.JOptionPane;

public class MenuPengelola {

    public static void pasang(JFrame asal, String nama) {
        pasang(asal, nama, -1);
    }

    public static void pasang(JFrame asal, String nama, int idUserAdmin) {
        JMenu menu = new JMenu("Menu");

        tambah(menu, asal, "Pembayaran",
                n -> new PembayaranForm(n), nama);

        tambah(menu, asal, "Data Kamar",
                n -> new FormKamar(n), nama);

        tambah(menu, asal, "Data Penghuni",
                n -> new FormDataPenghuni(n), nama);

        tambah(menu, asal, "Rincian Pembayaran",
                n -> new RincianPembayaranForm(n), nama);

        // Khusus Pengaduan: membutuhkan nama dan ID admin
        tambah(menu, asal, "Pengaduan",
                n -> new PengaduanForm(n, idUserAdmin), nama);

        tambah(menu, asal, "Pindah Kamar",
                n -> new PindahKamarForm(n, idUserAdmin), nama);

        JMenuBar bar = new JMenuBar();
        bar.add(menu);
        // Logout: konfirmasi dulu, lalu kembali ke halaman login
JMenu menuAkun = new JMenu("Akun");
JMenuItem itemLogout = new JMenuItem("Logout");
itemLogout.addActionListener(e -> {
    int pilih = JOptionPane.showConfirmDialog(asal,
            "Yakin ingin logout?", "Konfirmasi Logout",
            JOptionPane.YES_NO_OPTION);
    if (pilih == JOptionPane.YES_OPTION) {
        asal.dispose();
        new LoginForm().setVisible(true);
    }
});
menuAkun.add(itemLogout);
bar.add(menuAkun);
        asal.setJMenuBar(bar);
        asal.pack();
        asal.setLocationRelativeTo(null);
    }

    private static void tambah(JMenu menu, JFrame asal, String judul,
            Function<String, JFrame> pembuat, String nama) {

        JMenuItem item = new JMenuItem(judul);

        item.addActionListener(e -> {
            JFrame tujuan = pembuat.apply(nama);
            tujuan.setVisible(true);
            asal.dispose();
        });

        menu.add(item);
    }
}
