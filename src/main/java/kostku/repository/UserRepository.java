package kostku.repository;

import java.sql.*;
import kostku.model.User;
import kostku.util.Koneksi;

public class UserRepository implements UserFinder {
    @Override
    public User findByUsername(String username) throws SQLException {
        String sql = "SELECT id_user, nama, username, password, role FROM users WHERE username=?";
        try (PreparedStatement ps = Koneksi.getConnection().prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new User(rs.getInt("id_user"), rs.getString("nama"),
                            rs.getString("username"), rs.getString("password"), rs.getString("role"));
                }
            }
        }
        return null;
    }
}
