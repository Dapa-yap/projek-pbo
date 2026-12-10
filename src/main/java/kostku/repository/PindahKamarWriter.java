package kostku.repository;

/** ISP: operasi tulis pengelola dipisah dari operasi baca. */
public interface PindahKamarWriter {
    void setujui(int idPindah, int idUserAdmin) throws Exception;
    void tolak(int idPindah, int idUserAdmin) throws Exception;
}
