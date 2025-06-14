package smart_contact_manager.scm.controllers;

// import java.security.Principal;

// import org.slf4j.Logger;
// import org.slf4j.LoggerFactory;
// import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

// import smart_contact_manager.scm.entities.User;
// import smart_contact_manager.scm.helpers.Helper;
// import smart_contact_manager.scm.services.UserService;

@Controller
@RequestMapping(value="/user")
public class UserController {

    // @Autowired
    // private UserService userService;

    // private Logger logger = LoggerFactory.getLogger(UserController.class);

    @GetMapping("/dashboard")
    public String dashboard(){
        return "user/dashboard";
    }

    
    @GetMapping("/profile")
    public String profile(Model model,Authentication authentication){
       
       return "user/profile";
    }

}
