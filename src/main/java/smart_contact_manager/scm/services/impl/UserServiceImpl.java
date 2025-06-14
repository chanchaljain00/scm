package smart_contact_manager.scm.services.impl;

import java.util.List;
import java.util.Optional;

// import org.slf4j.Logger;
// import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import smart_contact_manager.scm.entities.User;
import smart_contact_manager.scm.helpers.AppConstant;
import smart_contact_manager.scm.helpers.ResourceNotFoundException;
import smart_contact_manager.scm.repositories.UserRepository;
import smart_contact_manager.scm.services.UserService;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public void deleteUser(int id) {
       User user = userRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("User not found."));   
       userRepository.delete(user);     
    }

    @Override
    public List<User> getAllUsers() {
        
        return userRepository.findAll();
    }

    @Override
    public Optional<User> getUserById(int userId) {
        return userRepository.findById(userId);
    }

    @Override
    public boolean isUserExist(int userId) {
        User user = userRepository.findById(userId).orElse(null);
        return user==null?false:true;
    }

    @Override
    public boolean isUserExistByEmail(String email) {
        User user = userRepository.findByEmail(email).orElse(null);
        return user==null?false:true;
    }

    @Override
    public User saveUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRoleList(List.of(AppConstant.ROLE_USER));
        return userRepository.save(user);
    }

    @Override
    public Optional<User> updateUser(User user) {
        User user1 = userRepository.findById(user.getId()).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        
        user1.setEmail(user.getEmail());
        user1.setName(user.getName());
        user1.setAbout(user.getAbout());
        user1.setPhone(user.getPhone());
        user1.setPassword(passwordEncoder.encode(user.getPassword()));
        user1.setProfilePic(user.getProfilePic());
        user1.setEmailVerified(user.isEmailVerified());
        user1.setEnabled(user.isEnabled());
        user1.setProvider(user.getProvider());
        user1.setPhoneVerified(user.isPhoneVerified());
        user1.setProviderUserId(user.getProviderUserId());

        user1.setRoleList(List.of(AppConstant.ROLE_USER));

        User update = userRepository.save(user1);

        return Optional.ofNullable(update);
    }

    @Override
    public User getUserByEmail(String email) {
        User user = userRepository.findByEmail(email).orElse(null);
        return user;
    }

}
