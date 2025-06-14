package smart_contact_manager.scm.controllers;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import smart_contact_manager.scm.entities.User;
import smart_contact_manager.scm.forms.UserForm;
import smart_contact_manager.scm.helpers.Helper;
import smart_contact_manager.scm.helpers.Message;
import smart_contact_manager.scm.helpers.MessageType;
import smart_contact_manager.scm.services.EmailService;
import smart_contact_manager.scm.services.UserService;

@Controller
public class HomeController {

    @Autowired
    private UserService userService;

    @Autowired
    private EmailService emailService;
    
    @GetMapping("/")
    public String home(){
        return "home";
    }

    @GetMapping("/about")
    public String About(){
        return "about";
    }

    @GetMapping("/contact")
    public String Contact(){
        return "contact";
    }

    // Registration page
    @GetMapping("/signup")
    public String signup(Model model){
        UserForm user = new UserForm();
        model.addAttribute("userForm", user);
        return "signup";
    }

    // Registration data processing
    @PostMapping("/register")
    public String register(@Valid @ModelAttribute UserForm userForm,BindingResult bindResult,HttpSession session,Model model){
        // System.out.println(userForm);

        // User user = User.builder()
        // .name(userForm.getName())
        // .about(userForm.getAbout())
        // .email(userForm.getEmail())
        // .password(userForm.getPassword())
        // .phone(userForm.getPhone())
        // .profilePic("https://images.pexels.com/photos/3792581/pexels-photo-3792581.jpeg")
        // .build();

        if(bindResult.hasErrors()){

            // System.out.println(bindResult.getAllErrors());
            // bindResult.getAllErrors().forEach(e -> System.out.println(e.getDefaultMessage()));
            // model.addAttribute("userForm", userForm);
            return "signup";
        }

        String emailToken = UUID.randomUUID().toString();

        User user = new User();
        user.setAbout(userForm.getAbout());
        user.setEmail(userForm.getEmail());
        user.setName(userForm.getName());
        user.setPassword(userForm.getPassword());
        user.setPhone(userForm.getPhone());
        user.setEnabled(false);
        user.setProfilePic("https://images.pexels.com/photos/3792581/pexels-photo-3792581.jpeg");
        user.setEmailToken(emailToken);

        Message message = Message.builder().content("Email has been send on registered email id.").type(MessageType.green).build();

        session.setAttribute("message",message);

        userService.saveUser(user);

        String emailLink = Helper.getLinkForEmailVerification(emailToken);

        emailService.sendEmail(userForm.getEmail(), "Email verification - Smart Contact Manager", emailLink);

        return "redirect:/signup";
    }

    // signup page
    @GetMapping("/login")
    public String login(){
        return "login";
    }
}
