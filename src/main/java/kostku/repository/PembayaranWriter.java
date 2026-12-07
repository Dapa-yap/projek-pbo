package kostku.repository;

public interface PembayaranWriter {
    void updateStatus(int id, String statusBaru) throws Exception;
}