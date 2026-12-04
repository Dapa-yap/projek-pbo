/*
 * Form pembayaran untuk penghuni KostKu.
 * Backend JDBC berada langsung di class ini.
 */
package kostku.view;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import kostku.util.Koneksi;

public class PembayaranPenghuniForm extends javax.swing.JFrame {

    private final String namaPenghuni;
    private int idTerpilih = -1;
    private String filterStatus = null;

    public PembayaranPenghuniForm(String nama) {
        initComponents();
        this.namaPenghuni = nama;
        setLocationRelativeTo(null);
        setResizable(false);
        setTitle("KostKu - Pembayaran Penghuni");
        lblUser.setText(nama + " (Penghuni)");
        lblSub.setText("Tagihan dan riwayat pembayaran Anda");
        lblVerifJudul.setText("Detail Tagihan");
        btnTerima.setText("Ajukan Bayar");
        btnTolak.setText("Muat Ulang");


        kosongkanDetail();
        loadTabel();
        tblPembayaran.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) tampilkanDetail();
        });
    }

    private String rupiah(int angka) {
        return "Rp " + String.format("%,d", angka).replace(',', '.');
    }

    // Mengambil hanya tagihan milik penghuni yang sedang login.
    private void loadTabel() {
        DefaultTableModel m = new DefaultTableModel(
            new String[]{"ID", "Periode", "Kamar", "Jumlah", "Jatuh Tempo", "Status"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        String sql = "SELECT id_bayar, periode, kamar, jumlah, jatuh_tempo, status "
                   + "FROM pembayaran WHERE penghuni=? "
                   + (filterStatus == null ? "" : "AND status=? ")
                   + "ORDER BY jatuh_tempo DESC, id_bayar DESC";
        try (PreparedStatement ps = Koneksi.getConnection().prepareStatement(sql)) {
            ps.setString(1, namaPenghuni);
            if (filterStatus != null) ps.setString(2, filterStatus);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    m.addRow(new Object[]{rs.getInt("id_bayar"), rs.getString("periode"),
                        rs.getString("kamar"), rupiah(rs.getInt("jumlah")),
                        rs.getDate("jatuh_tempo"), rs.getString("status")});
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal mengambil tagihan: " + e.getMessage());
        }
        tblPembayaran.setModel(m);
        // Kolom ID tetap ada untuk proses update, tetapi disembunyikan dari penghuni.
        tblPembayaran.getColumnModel().getColumn(0).setMinWidth(0);
        tblPembayaran.getColumnModel().getColumn(0).setMaxWidth(0);
        tblPembayaran.getColumnModel().getColumn(0).setWidth(0);
        tblPembayaran.setRowHeight(28);
        tblPembayaran.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
        kosongkanDetail();
    }

    private void tampilkanDetail() {
        int row = tblPembayaran.getSelectedRow();
        if (row < 0) return;
        idTerpilih = (int) tblPembayaran.getValueAt(row, 0);
        lblInfo.setText("Tagihan dipilih:");
        lblPenghuni.setText(namaPenghuni);
        lblKamar.setText("Kamar " + tblPembayaran.getValueAt(row, 2));
        lblPeriode.setText("Periode: " + tblPembayaran.getValueAt(row, 1));
        lblJumlah.setText("Jumlah: " + tblPembayaran.getValueAt(row, 3));
        lblStatus.setText("Status: " + tblPembayaran.getValueAt(row, 5));
        String status = tblPembayaran.getValueAt(row, 5).toString();
        btnTerima.setEnabled(status.equalsIgnoreCase("Belum Dibayar") || status.equalsIgnoreCase("Terlambat"));
    }

    private void kosongkanDetail() {
        idTerpilih = -1;
        lblInfo.setText("Pilih tagihan untuk melihat detail pembayaran.");
        lblPenghuni.setText(""); lblKamar.setText(""); lblPeriode.setText("");
        lblJumlah.setText(""); lblStatus.setText("");
        btnTerima.setEnabled(false);
    }

    // Penghuni mengajukan pembayaran; status berubah menjadi Menunggu verifikasi.
    private void ajukanPembayaran() {
        if (idTerpilih < 0) {
            JOptionPane.showMessageDialog(this, "Pilih tagihan terlebih dahulu.");
            return;
        }
        int konfirmasi = JOptionPane.showConfirmDialog(this,
            "Ajukan pembayaran untuk tagihan ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (konfirmasi != JOptionPane.YES_OPTION) return;
        String sql = "UPDATE pembayaran SET status='Menunggu' "
                   + "WHERE id_bayar=? AND penghuni=? AND status IN ('Belum Dibayar','Terlambat')";
        try (PreparedStatement ps = Koneksi.getConnection().prepareStatement(sql)) {
            ps.setInt(1, idTerpilih);
            ps.setString(2, namaPenghuni);
            int hasil = ps.executeUpdate();
            if (hasil > 0) JOptionPane.showMessageDialog(this, "Pengajuan pembayaran berhasil dikirim. Menunggu verifikasi pengelola.");
            else JOptionPane.showMessageDialog(this, "Tagihan tidak dapat diajukan. Periksa status pembayaran.");
            loadTabel();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal mengajukan pembayaran: " + e.getMessage());
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        btnPembayaran = new javax.swing.JButton();
        btnSurvey = new javax.swing.JButton();
        lblUser = new javax.swing.JLabel();
        btnKeluar = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        lblJudul = new javax.swing.JLabel();
        lblSub = new javax.swing.JLabel();
        btnSemua = new javax.swing.JButton();
        btnMenunggu = new javax.swing.JButton();
        btnBelum = new javax.swing.JButton();
        btnLunas = new javax.swing.JButton();
        btnTerlambat = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblPembayaran = new javax.swing.JTable();
        PanelVerifikasi = new javax.swing.JPanel();
        lblVerifJudul = new javax.swing.JLabel();
        lblInfo = new javax.swing.JLabel();
        lblPenghuni = new javax.swing.JLabel();
        lblKamar = new javax.swing.JLabel();
        lblPeriode = new javax.swing.JLabel();
        lblJumlah = new javax.swing.JLabel();
        lblStatus = new javax.swing.JLabel();
        btnTerima = new javax.swing.JButton();
        btnTolak = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("KOSTKU");

        btnPembayaran.setText("Pembayaran");

        btnSurvey.setText("Survey");
        btnSurvey.addActionListener(this::btnSurveyActionPerformed);

        lblUser.setText("Nama Penghuni (Penghuni)");

        btnKeluar.setText("Keluar");
        btnKeluar.addActionListener(this::btnKeluarActionPerformed);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(29, 29, 29)
                        .addComponent(jLabel1))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(btnPembayaran))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnSurvey)
                            .addComponent(lblUser)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(41, 41, 41)
                        .addComponent(btnKeluar)))
                .addContainerGap(16, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(btnPembayaran)
                .addGap(18, 18, 18)
                .addComponent(btnSurvey)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 847, Short.MAX_VALUE)
                .addComponent(lblUser, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnKeluar)
                .addGap(66, 66, 66))
        );

        lblJudul.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblJudul.setText("PEMBAYARAN");

        lblSub.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblSub.setText("Tagihan dan riwayat pembayaran Anda");

        btnSemua.setText("Semua");
        btnSemua.addActionListener(this::btnSemuaActionPerformed);

        btnMenunggu.setText("Menunggu");
        btnMenunggu.addActionListener(this::btnMenungguActionPerformed);

        btnBelum.setText("Belum Dibayar");
        btnBelum.addActionListener(this::btnBelumActionPerformed);

        btnLunas.setText("Lunas");
        btnLunas.addActionListener(this::btnLunasActionPerformed);

        btnTerlambat.setText("Terlambat");
        btnTerlambat.addActionListener(this::btnTerlambatActionPerformed);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("Daftar Tagihan");

        jScrollPane1.setBackground(new java.awt.Color(51, 0, 255));
        jScrollPane1.setForeground(new java.awt.Color(51, 153, 0));

        tblPembayaran.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {
                "ID", "Periode", "Kamar", "Jumlah", "Jatuh Tempo", "Status"
            }
        ) {
            public boolean isCellEditable(int row, int column) { return false; }
        });
        jScrollPane1.setViewportView(tblPembayaran);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 462, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(14, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 800, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(44, Short.MAX_VALUE))
        );

        lblVerifJudul.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblVerifJudul.setText("Detail Tagihan");

        lblInfo.setText("<html>Pilih tagihan untuk melihat detail pembayaran.</html>");

        btnTerima.setText("Ajukan Bayar");
        btnTerima.addActionListener(this::btnTerimaActionPerformed);

        btnTolak.setText("Muat Ulang");
        btnTolak.addActionListener(this::btnTolakActionPerformed);

        javax.swing.GroupLayout PanelVerifikasiLayout = new javax.swing.GroupLayout(PanelVerifikasi);
        PanelVerifikasi.setLayout(PanelVerifikasiLayout);
        PanelVerifikasiLayout.setHorizontalGroup(
            PanelVerifikasiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelVerifikasiLayout.createSequentialGroup()
                .addGroup(PanelVerifikasiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PanelVerifikasiLayout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addGroup(PanelVerifikasiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblVerifJudul, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(PanelVerifikasiLayout.createSequentialGroup()
                                .addGroup(PanelVerifikasiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblInfo, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(PanelVerifikasiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(lblPeriode, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGroup(PanelVerifikasiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                            .addComponent(lblKamar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 112, Short.MAX_VALUE)
                                            .addComponent(lblPenghuni, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                                .addGap(0, 39, Short.MAX_VALUE))))
                    .addGroup(PanelVerifikasiLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(PanelVerifikasiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lblJumlah, javax.swing.GroupLayout.DEFAULT_SIZE, 103, Short.MAX_VALUE)
                            .addComponent(lblStatus, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(PanelVerifikasiLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(btnTerima)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnTolak)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        PanelVerifikasiLayout.setVerticalGroup(
            PanelVerifikasiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelVerifikasiLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(lblVerifJudul)
                .addGap(18, 18, 18)
                .addComponent(lblInfo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(113, 113, 113)
                .addComponent(lblPenghuni, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(77, 77, 77)
                .addComponent(lblKamar, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(60, 60, 60)
                .addComponent(lblPeriode, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(61, 61, 61)
                .addComponent(lblJumlah, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31)
                .addComponent(lblStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(70, 70, 70)
                .addGroup(PanelVerifikasiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTerima)
                    .addComponent(btnTolak))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(btnSemua)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnMenunggu)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnBelum)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnLunas)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnTerlambat))
                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(lblJudul, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblSub, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(84, 84, 84)
                .addComponent(PanelVerifikasi, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lblJudul)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblSub)
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSemua)
                    .addComponent(btnMenunggu)
                    .addComponent(btnBelum)
                    .addComponent(btnLunas)
                    .addComponent(btnTerlambat))
                .addGap(30, 30, 30)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(PanelVerifikasi, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnLunasActionPerformed(java.awt.event.ActionEvent evt) { filterStatus = "Lunas"; loadTabel(); }
    private void btnTerimaActionPerformed(java.awt.event.ActionEvent evt) { ajukanPembayaran(); }
    private void btnSemuaActionPerformed(java.awt.event.ActionEvent evt) { filterStatus = null; loadTabel(); }
    private void btnMenungguActionPerformed(java.awt.event.ActionEvent evt) { filterStatus = "Menunggu"; loadTabel(); }
    private void btnBelumActionPerformed(java.awt.event.ActionEvent evt) { filterStatus = "Belum Dibayar"; loadTabel(); }
    private void btnTerlambatActionPerformed(java.awt.event.ActionEvent evt) { filterStatus = "Terlambat"; loadTabel(); }
    private void btnTolakActionPerformed(java.awt.event.ActionEvent evt) { loadTabel(); }
    private void btnKeluarActionPerformed(java.awt.event.ActionEvent evt) { dispose(); new LoginForm().setVisible(true); }
    private void btnSurveyActionPerformed(java.awt.event.ActionEvent evt) { JOptionPane.showMessageDialog(this, "Halaman Survey belum dibuat."); }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new PembayaranPenghuniForm("Budi Santoso").setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel PanelVerifikasi;
    private javax.swing.JButton btnBelum;
    private javax.swing.JButton btnKeluar;
    private javax.swing.JButton btnLunas;
    private javax.swing.JButton btnMenunggu;
    private javax.swing.JButton btnPembayaran;
    private javax.swing.JButton btnSemua;
    private javax.swing.JButton btnSurvey;
    private javax.swing.JButton btnTerima;
    private javax.swing.JButton btnTerlambat;
    private javax.swing.JButton btnTolak;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblInfo;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JLabel lblJumlah;
    private javax.swing.JLabel lblKamar;
    private javax.swing.JLabel lblPenghuni;
    private javax.swing.JLabel lblPeriode;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblSub;
    private javax.swing.JLabel lblUser;
    private javax.swing.JLabel lblVerifJudul;
    private javax.swing.JTable tblPembayaran;
    // End of variables declaration//GEN-END:variables
}
