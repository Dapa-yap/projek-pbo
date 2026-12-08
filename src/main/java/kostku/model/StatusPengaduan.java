package kostku.model;

/** Status siklus hidup sebuah pengaduan. */
public enum StatusPengaduan {
    DIAJUKAN("Diajukan"),
    DIPROSES("Diproses"),
    SELESAI("Selesai");

    private final String label;

    StatusPengaduan(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    /** Cocokkan teks dari database (tidak peka huruf besar/kecil). null jika tidak dikenal. */
    public static StatusPengaduan dari(String teks) {
        if (teks == null) return null;
        for (StatusPengaduan s : values()) {
            if (s.label.equalsIgnoreCase(teks.trim())) return s;
        }
        return null;
    }
}
