-- Jalankan setelah backup database kostku (phpMyAdmin > tab SQL).
CREATE TABLE IF NOT EXISTS pindah_kamar (
    id_pindah        INT AUTO_INCREMENT PRIMARY KEY,
    id_penghuni      INT NOT NULL,
    id_kamar_asal    INT NOT NULL,
    id_kamar_tujuan  INT NOT NULL,
    tanggal_pindah   DATE NOT NULL,
    alasan           VARCHAR(255) NOT NULL,
    status           VARCHAR(20) NOT NULL DEFAULT 'Menunggu',  -- Menunggu | Selesai | Ditolak
    tanggal_diajukan DATE NOT NULL,
    id_user_proses   INT NULL,
    tanggal_proses   DATETIME NULL,
    CONSTRAINT fk_pindah_penghuni FOREIGN KEY (id_penghuni)     REFERENCES penghuni(id),
    CONSTRAINT fk_pindah_asal     FOREIGN KEY (id_kamar_asal)   REFERENCES kamar(id_kamar),
    CONSTRAINT fk_pindah_tujuan   FOREIGN KEY (id_kamar_tujuan) REFERENCES kamar(id_kamar)
);
