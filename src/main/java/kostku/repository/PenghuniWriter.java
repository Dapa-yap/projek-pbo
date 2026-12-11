/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */

// Interface khusus untuk mengelola perubahan data penghuni.
// Menyediakan fungsi tambah, ubah, dan hapus data penghuni.


package kostku.repository;

import kostku.model.Penghuni;

public interface PenghuniWriter {
    void tambah(Penghuni p) throws Exception;
    void ubah(Penghuni p) throws Exception;
    void hapus(int id) throws Exception;
}