package kostku.util;

import java.time.LocalDate;
import java.util.Date;

/** Format tampilan yang dipakai bersama oleh layar-layar KostKu. */
public final class Format {
    private static final String[] BULAN =
        {"Jan", "Feb", "Mar", "Apr", "Mei", "Jun", "Jul", "Agu", "Sep", "Okt", "Nov", "Des"};

    private Format() {}

    /** 1500000 -> "Rp 1.500.000" */
    public static String rupiah(long angka) {
        return "Rp " + String.format("%,d", angka).replace(',', '.');
    }

    /** 2026-12-07 -> "7 Des 2026" */
    public static String tanggal(Date tgl) {
        if (tgl == null) return "-";
        LocalDate d = (tgl instanceof java.sql.Date)
                ? ((java.sql.Date) tgl).toLocalDate()
                : new java.sql.Date(tgl.getTime()).toLocalDate();
        return d.getDayOfMonth() + " " + BULAN[d.getMonthValue() - 1] + " " + d.getYear();
    }
}
