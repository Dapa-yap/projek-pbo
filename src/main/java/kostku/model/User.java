package kostku.model;

public class User {
    private final String nama;
    private final String password; // hash
    private final String role;

    public User(String nama, String password, String role) {
        this.nama = nama;
        this.password = password;
        this.role = role;
    }
    public String getNama() { return nama; }
    public String getPassword() { return password; }
    public String getRole() { return role; }
}