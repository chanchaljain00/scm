package smart_contact_manager.scm.controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import jakarta.servlet.http.HttpServletRequest;
import smart_contact_manager.scm.entities.User;
import smart_contact_manager.scm.helpers.Helper;
import smart_contact_manager.scm.services.UserService;

@ControllerAdvice
public class RootController {

    Logger logger = LoggerFactory.getLogger(this.getClass());
    
    @Autowired
    private UserService userService;

    @ModelAttribute
    public void addLoggedInUserInformation(HttpServletRequest request, Model model,Authentication authentication){
        if(authentication==null) return;
        String email = Helper.getEmailOfLoggedInUser(authentication);
        logger.info("User logged in {}: ",email);

        User user = userService.getUserByEmail(email);
        model.addAttribute("loggedInUser",user);

        System.out.println("request.getRequestURI");
        System.out.println(request.getRequestURI());
        model.addAttribute("currentPath",request.getRequestURI());

        System.out.println(user);
    }

}
