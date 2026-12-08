package kostku.repository;

/** ISP: operasi tulis dipisah dari operasi baca. */
public interface PengaduanWriter {
    void updateStatus(int id, String statusBaru) throws Exception;
}
