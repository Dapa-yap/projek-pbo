/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package kostku.model;

import java.awt.Color;

public enum StatusKamar {

    KOSONG(Color.GREEN),
    TERISI(Color.RED),
    BOOKING(Color.YELLOW),
    DIPERBAIKI(Color.GRAY);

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

