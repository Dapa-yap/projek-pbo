/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


// Mengatur jenis status kamar, yaitu Kosong,
// Terisi, Booking, dan Diperbaiki.
// Menentukan warna sesuai status kamar.


package kostku.model;

import java.awt.Color;

public enum StatusKamar {

    KOSONG(Color.GRAY),
    TERISI(Color.GREEN),
    BOOKING(Color.YELLOW),
    DIPERBAIKI(Color.ORANGE);

    private final Color warna;

    StatusKamar(Color warna) {
        this.warna = warna;
    }

    public Color getWarna() {
        return warna;
    }

    public static StatusKamar dari(String status) {
        try {
            return StatusKamar.valueOf(status.toUpperCase());
        } catch (IllegalArgumentException | NullPointerException e) {
            return null;
        }
    }
}

