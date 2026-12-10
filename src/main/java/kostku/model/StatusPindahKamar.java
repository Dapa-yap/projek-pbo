package kostku.model;

/** Status siklus hidup pengajuan pindah kamar. */
public enum StatusPindahKamar {
    MENUNGGU("Menunggu"),
    SELESAI("Selesai"),
    DITOLAK("Ditolak");

    private final String label;

    StatusPindahKamar(String label) { this.label = label; }

    public String getLabel() { return label; }

    public static StatusPindahKamar dari(String teks) {
        if (teks == null) return null;
        for (StatusPindahKamar s : values()) {
            if (s.label.equalsIgnoreCase(teks.trim())) return s;
        }
        return null;
    }
}
