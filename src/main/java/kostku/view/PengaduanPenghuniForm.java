package kostku.view;

import kostku.model.Pengaduan;
import kostku.repository.PengaduanRepository;
import kostku.service.PengaduanService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * Form pengaduan untuk penghuni KostKu.
 */
public class PengaduanPenghuniForm extends javax.swing.JFrame {

    private final PengaduanRepository repository = new PengaduanRepository();
    private final PengaduanService service = new PengaduanService(repository);
    private final String namaPenghuni;
    private final int idUser;
    private JTextField txtJudul;
    private JComboBox<String> cmbKategori;
    private JTextArea txtDeskripsi;
    private JTable tblPengaduan;
    private DefaultTableModel modelTabel;

    public PengaduanPenghuniForm(String nama) {
        this(0, nama);
    }

    public PengaduanPenghuniForm(int idUser, String nama) {
        initComponents();
        this.idUser = idUser;
        this.namaPenghuni = nama == null ? "" : nama;
        setTitle("KostKu - Pengaduan Penghuni");
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(900, 620));
        setSize(1050, 700);
        setLocationRelativeTo(null);
        buatTampilanSederhana();
        muatRiwayat();
    }

    // Tampilan runtime dibuat sederhana mengikuti halaman Pembayaran.
    private void buatTampilanSederhana() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(new Color(242, 242, 242));

        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(205, 0));
        sidebar.setBackground(new Color(242, 242, 242));
        sidebar.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, Color.LIGHT_GRAY));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        JLabel logo = new JLabel("KOSTKU");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        logo.setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 0));
        JButton btnPembayaranMenu = new JButton("Pembayaran");
        JButton btnPengaduanMenu = new JButton("Pengaduan");
        JButton btnPindahMenu = new JButton("Pindah Kamar");
        JButton btnKeluarMenu = new JButton("Keluar");
        for (JButton b : new JButton[]{btnPembayaranMenu, btnPengaduanMenu, btnPindahMenu, btnKeluarMenu}) {
            b.setAlignmentX(Component.CENTER_ALIGNMENT);
            b.setMaximumSize(new Dimension(150, 30));
        }
        btnPembayaranMenu.addActionListener(e -> {
            dispose();
            new PembayaranPenghuniForm(idUser, namaPenghuni).setVisible(true);
        });
        btnPengaduanMenu.setEnabled(false);
        btnPindahMenu.addActionListener(e -> {
            dispose();
            new PindahKamarPenghuniForm(idUser, namaPenghuni).setVisible(true);
        });
        btnKeluarMenu.addActionListener(e -> {
            dispose();
            new LoginForm().setVisible(true);
        });
        sidebar.add(logo);
        sidebar.add(btnPembayaranMenu);
        sidebar.add(Box.createVerticalStrut(20));
        sidebar.add(btnPengaduanMenu);
        sidebar.add(Box.createVerticalStrut(20));
        sidebar.add(btnPindahMenu);
        sidebar.add(Box.createVerticalGlue());
        JLabel user = new JLabel(namaPenghuni + " (Penghuni)");
        user.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 8));
        sidebar.add(user);
        sidebar.add(btnKeluarMenu);
        sidebar.add(Box.createVerticalStrut(20));

        JPanel main = new JPanel(new BorderLayout(0, 18));
        main.setBackground(new Color(242, 242, 242));
        main.setBorder(BorderFactory.createEmptyBorder(22, 36, 24, 28));
        JPanel heading = new JPanel();
        heading.setOpaque(false);
        heading.setLayout(new BoxLayout(heading, BoxLayout.Y_AXIS));
        JLabel title = new JLabel("PENGADUAN");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        JLabel sub = new JLabel("Kirim pengaduan dan lihat riwayat pengaduan Anda");
        sub.setFont(new Font("Segoe UI", Font.BOLD, 14));
        heading.add(title);
        heading.add(Box.createVerticalStrut(12));
        heading.add(sub);

        JPanel center = new JPanel();
        center.setBackground(Color.WHITE);
        center.setBorder(BorderFactory.createEmptyBorder(18, 22, 18, 22));
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        JLabel formTitle = new JLabel("Form Pengaduan");
        formTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        center.add(formTitle);
        center.add(Box.createVerticalStrut(14));

        JPanel fields = new JPanel(new GridBagLayout());
        fields.setOpaque(false);
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(5, 4, 5, 10);
        g.anchor = GridBagConstraints.WEST;
        g.fill = GridBagConstraints.HORIZONTAL;
        cmbKategori = new JComboBox<>(new String[]{
            "Fasilitas Kamar",
            "Kebersihan",
            "Keamanan",
            "Pembayaran",
            "Pelayanan Pengelola",
            "Lainnya"
        });
        txtJudul = new JTextField(28);
        txtDeskripsi = new JTextArea(4, 28);
        txtDeskripsi.setLineWrap(true);
        txtDeskripsi.setWrapStyleWord(true);
        tambahBaris(fields, g, 0, "Kategori", cmbKategori);
        tambahBaris(fields, g, 1, "Judul", txtJudul);
        tambahBaris(fields, g, 2, "Deskripsi", new JScrollPane(txtDeskripsi));
        center.add(fields);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        actions.setOpaque(false);
        JButton btnKirim = new JButton("Kirim Pengaduan");
        JButton btnReset = new JButton("Reset");
        JButton btnRefresh = new JButton("Muat Ulang");
        actions.add(btnKirim);
        actions.add(btnReset);
        actions.add(btnRefresh);
        center.add(actions);
        center.add(Box.createVerticalStrut(12));
        JLabel riwayat = new JLabel("Riwayat Pengaduan");
        riwayat.setFont(new Font("Segoe UI", Font.BOLD, 16));
        center.add(riwayat);
        center.add(Box.createVerticalStrut(8));
        modelTabel = new DefaultTableModel(new String[]{"Tanggal", "Kategori", "Judul", "Status", "Tanggapan"}, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        tblPengaduan = new JTable(modelTabel);
        tblPengaduan.setRowHeight(25);
        JScrollPane scroll = new JScrollPane(tblPengaduan);
        scroll.setPreferredSize(new Dimension(700, 190));
        center.add(scroll);

        btnKirim.addActionListener(e -> kirimPengaduan());
        btnReset.addActionListener(e -> {
            txtJudul.setText("");
            txtDeskripsi.setText("");
            cmbKategori.setSelectedIndex(0);
        });
        btnRefresh.addActionListener(e -> muatRiwayat());
        main.add(heading, BorderLayout.NORTH);
        main.add(center, BorderLayout.CENTER);
        root.add(sidebar, BorderLayout.WEST);
        root.add(main, BorderLayout.CENTER);
        setContentPane(root);
    }

    private void tambahBaris(JPanel panel, GridBagConstraints g, int row, String label, Component input) {
        g.gridx = 0;
        g.gridy = row;
        g.weightx = 0;
        panel.add(new JLabel(label), g);
        g.gridx = 1;
        g.weightx = 1;
        panel.add(input, g);
    }

    private void kirimPengaduan() {
        try {
            service.kirim(idUser, (String) cmbKategori.getSelectedItem(), txtJudul.getText(), txtDeskripsi.getText());
            JOptionPane.showMessageDialog(this, "Pengaduan berhasil dikirim.");
            txtJudul.setText("");
            txtDeskripsi.setText("");
            cmbKategori.setSelectedIndex(0);
            muatRiwayat();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Gagal mengirim pengaduan: " + ex.getMessage(), "Pengaduan", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void muatRiwayat() {
        if (modelTabel == null) {
            return;
        }
        modelTabel.setRowCount(0);
        try {
            for (Pengaduan p : service.riwayat(idUser)) {
                modelTabel.addRow(new Object[]{p.getTanggal(), p.getKategori(), p.getJudul(), p.getStatus(), p.getTanggapan()});
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Gagal memuat riwayat pengaduan: " + ex.getMessage());
        }
    }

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

        lblUser.setText("Pak Hartono (Pengelola)");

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
        lblSub.setText("Verifikasi bukti transfer penghuni");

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
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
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
        lblVerifJudul.setText("Verifikasi Bukti");

        lblInfo.setText("<html>Pilih salah satu tagihan untuk melihat bukti transfer.</html>");

        btnTerima.setText("Terima");
        btnTerima.addActionListener(this::btnTerimaActionPerformed);

        btnTolak.setText("Tolak");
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

    // Handler bawaan dari pasangan form NetBeans yang dipertahankan agar Design tetap dapat dibuka.
    private void btnLunasActionPerformed(java.awt.event.ActionEvent evt) {
    }

    private void btnTerimaActionPerformed(java.awt.event.ActionEvent evt) {
    }

    private void btnSemuaActionPerformed(java.awt.event.ActionEvent evt) {
    }

    private void btnMenungguActionPerformed(java.awt.event.ActionEvent evt) {
    }

    private void btnBelumActionPerformed(java.awt.event.ActionEvent evt) {
    }

    private void btnTerlambatActionPerformed(java.awt.event.ActionEvent evt) {
    }

    private void btnTolakActionPerformed(java.awt.event.ActionEvent evt) {
    }

    private void btnKeluarActionPerformed(java.awt.event.ActionEvent evt) {
        dispose();
        new LoginForm().setVisible(true);
    }

    private void btnSurveyActionPerformed(java.awt.event.ActionEvent evt) {
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new PengaduanPenghuniForm("Budi Santoso").setVisible(true));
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
