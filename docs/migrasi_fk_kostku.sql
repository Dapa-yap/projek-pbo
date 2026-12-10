-- Jalankan setelah backup database kostku.
-- Script ini mengisi kolom FK baru dari kolom teks lama.
-- Periksa hasil SELECT terlebih dahulu, terutama jika ada nama penghuni yang sama.

-- 0. Pemeriksaan awal: nama akun penghuni yang duplikat perlu dibereskan manual.
SELECT nama, COUNT(*) AS jumlah_akun
FROM users
WHERE role = 'penghuni'
GROUP BY nama
HAVING COUNT(*) > 1;

-- 1. Hubungkan penghuni dengan akun dan kamar.
UPDATE penghuni p
JOIN users u ON u.nama = p.nama AND u.role = 'penghuni'
JOIN kamar k ON k.kode = p.nomor_kamar
SET p.id_user = u.id_user,
    p.id_kamar = k.id_kamar
WHERE p.id_user IS NULL OR p.id_kamar IS NULL;

-- 2. Hubungkan tagihan dengan penghuni dan kamar.
UPDATE pembayaran b
JOIN penghuni p ON p.nama = b.penghuni
JOIN kamar k ON k.kode = b.kamar
SET b.id_penghuni = p.id,
    b.id_kamar = k.id_kamar
WHERE b.id_penghuni IS NULL OR b.id_kamar IS NULL;

-- 3. Hubungkan pengaduan penghuni dengan penghuni dan kamar.
UPDATE pengaduan a
JOIN penghuni p ON p.nama = a.nama_penghuni
JOIN kamar k ON k.kode = a.nomor_kamar
SET a.id_penghuni = p.id,
    a.id_kamar = k.id_kamar
WHERE a.id_penghuni IS NULL OR a.id_kamar IS NULL;

-- 4. Hubungkan pengaduan pengelola dengan kamar.
UPDATE pengaduanpengelola a
JOIN kamar k ON k.kode = a.kamar
SET a.id_kamar = k.id_kamar
WHERE a.id_kamar IS NULL;

-- 5. Hubungkan survey dengan kamar.
UPDATE survey s
JOIN kamar k ON k.kode = s.kamar
SET s.id_kamar = k.id_kamar
WHERE s.id_kamar IS NULL;

-- 6. Verifikasi data yang belum terhubung.
SELECT 'penghuni tanpa user/kamar' AS pemeriksaan, COUNT(*) AS jumlah
FROM penghuni WHERE id_user IS NULL OR id_kamar IS NULL
UNION ALL
SELECT 'pembayaran tanpa penghuni/kamar', COUNT(*)
FROM pembayaran WHERE id_penghuni IS NULL OR id_kamar IS NULL
UNION ALL
SELECT 'pengaduan tanpa penghuni/kamar', COUNT(*)
FROM pengaduan WHERE id_penghuni IS NULL OR id_kamar IS NULL
UNION ALL
SELECT 'pengaduan pengelola tanpa kamar', COUNT(*)
FROM pengaduanpengelola WHERE id_kamar IS NULL
UNION ALL
SELECT 'survey tanpa kamar', COUNT(*)
FROM survey WHERE id_kamar IS NULL;
