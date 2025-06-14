package smart_contact_manager.scm.services;

import java.util.List;
import java.util.Optional;

import smart_contact_manager.scm.entities.User;

public interface UserService {

    User saveUser(User user);
    Optional<User> getUserById(int userId);
    Optional<User> updateUser(User user);
    void deleteUser(int id);
    boolean isUserExist(int userId);
    boolean isUserExistByEmail(String email);
    List<User> getAllUsers();
    User getUserByEmail(String email);
}
