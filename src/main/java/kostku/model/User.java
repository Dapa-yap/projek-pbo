package kostku.model;

public class User {
    private final int idUser;
    private final String nama;
    private final String username;
    private final String password;
    private final String role;

    public User(int idUser, String nama, String username, String password, String role) {
        this.idUser = idUser;
        this.nama = nama;
        this.username = username;
        this.password = password;
        this.role = role;
    }

    /** Constructor lama dipertahankan agar pemanggilan lama tidak langsung rusak. */
    public User(String nama, String password, String role) {
        this(0, nama, null, password, role);
    }

    public int getIdUser() { return idUser; }
    public String getNama() { return nama; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getRole() { return role; }
}
