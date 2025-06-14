package smart_contact_manager.scm.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import smart_contact_manager.scm.entities.User;
import smart_contact_manager.scm.repositories.UserRepository;

@Controller
@RequestMapping(value = "/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/verify-email")
    public String verifyEmail(@RequestParam("token") String token){
        System.out.println("Email verification token:- "+token);

        User user = userRepository.findByEmailToken(token).orElse(null);

        if(user!=null){
            if(user.getEmailToken().equals(token)){
                user.setEmailVerified(true);
                user.setEnabled(true);
                userRepository.save(user);
                return "success_page";
            }
        }
        
        return "error_page";
    }

}
