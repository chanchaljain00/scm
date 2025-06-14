package smart_contact_manager.scm.helpers;

import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;


public class Helper {

    public static String getEmailOfLoggedInUser(Authentication authentication)
    {

        String email="";    
       if(authentication instanceof OAuth2AuthenticationToken){

           var OAuth2AuthenticationToken = (OAuth2AuthenticationToken) authentication;
    
           String authorisedClientRegisteredId  = OAuth2AuthenticationToken.getAuthorizedClientRegistrationId();
    
           var OAuth2User  = (OAuth2User) authentication.getPrincipal();
           
           if(authorisedClientRegisteredId.equalsIgnoreCase("google")){
            System.out.println("getting email form google");
            email = OAuth2User.getAttribute("email").toString();
    
           }else if(authorisedClientRegisteredId.equalsIgnoreCase("github")){
            System.out.println("getting email form github");
            email = OAuth2User.getAttribute("email")!=null?OAuth2User.getAttribute("email").toString()
            :OAuth2User.getAttribute("login").toString()+"@gmail.com";
           }
       }else{
            System.out.println("Get data from database");
            email = authentication.getName();
        }

        return email;
    }

    public static String getLinkForEmailVerification(String emailToken){
        String link = AppConstant.host+"auth/verify-email?token="+emailToken;
        return link;
    }
}
