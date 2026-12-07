package kostku.repository;
import kostku.model.User;

public interface UserFinder {
    User findByUsername(String username) throws Exception;
}