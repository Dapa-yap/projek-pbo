package kostku.service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import org.mindrot.jbcrypt.BCrypt;
import kostku.model.User;
import kostku.repository.UserFinder;

public class AuthService {
    private final UserFinder finder;

    public AuthService(UserFinder finder) {
        this.finder = finder;
    }

    /** return User kalau berhasil, null kalau gagal */
    public User login(String username, String password) throws Exception {
        User u = finder.findByUsername(username);
        if (u != null && cekPassword(password, u.getPassword())) {
            return u;
        }
        return null;
    }

    private boolean cekPassword(String input, String hash) throws Exception {
        if (hash == null) return false;

        if (hash.startsWith("$2y$") || hash.startsWith("$2a$") || hash.startsWith("$2b$")) {
            return BCrypt.checkpw(input, "$2a$" + hash.substring(4));
        }
        if (hash.length() == 64) {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] bytes = md.digest(input.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) sb.append(String.format("%02x", b));
            return sb.toString().equalsIgnoreCase(hash);
        }
        return false;
    }
}

