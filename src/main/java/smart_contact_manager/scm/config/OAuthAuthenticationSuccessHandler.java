package smart_contact_manager.scm.config;

import java.io.IOException;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
// import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.DefaultRedirectStrategy;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import smart_contact_manager.scm.entities.Provider;
import smart_contact_manager.scm.entities.User;
import smart_contact_manager.scm.helpers.AppConstant;
import smart_contact_manager.scm.repositories.UserRepository;

@Component
public class OAuthAuthenticationSuccessHandler implements AuthenticationSuccessHandler {

    @Autowired
    UserRepository userRepository;

    Logger logger = LoggerFactory.getLogger(OAuthAuthenticationSuccessHandler.class);

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
            Authentication authentication) throws IOException, ServletException {
                logger.info("OAuthAuthenticationSuccessHandler");

                var OAuth2AuthenticationToken = (OAuth2AuthenticationToken) authentication;

                String authorisedClientRegistrationId  = OAuth2AuthenticationToken.getAuthorizedClientRegistrationId();
                
                logger.info(authorisedClientRegistrationId);

                // DefaultOAuth2User user  = (DefaultOAuth2User)authentication.getPrincipal();
                OAuth2User user = (OAuth2User) authentication.getPrincipal();
                // user.getAttributes().forEach((key,value)->{
                //     logger.info("{}=>{}",key, value);
                // });

                 User user1 = new User();
                 user1.setEnabled(true);
                 user1.setEmailVerified(true);
                 user1.setRoleList(List.of(AppConstant.ROLE_USER));
                 user1.setProviderUserId(user.getName());
                 user1.setPassword("password");
                 user1.setAbout("Hye i am through social providers");

                 
                String email="";

                if(authorisedClientRegistrationId.equalsIgnoreCase("google")){
                    email = user.getAttribute("email").toString();
                    user1.setName(user.getAttribute("name").toString());
                    user1.setEmail(email);
                    user1.setProfilePic(user.getAttribute("picture").toString());
                    user1.setProvider(Provider.GOOGLE);
                }else if(authorisedClientRegistrationId.equalsIgnoreCase("github")){
                    email = user.getAttribute("email")!=null?user.getAttribute("email").toString():
                    user.getAttribute("login").toString()+"@gmail.com";

                    user1.setName(user.getAttribute("login").toString());
                    user1.setEmail(email);
                    user1.setProvider(Provider.GITHUB);
                    user1.setProfilePic(user.getAttribute("avatar_url").toString());

                }else if(authorisedClientRegistrationId.equalsIgnoreCase("linkedin")){

                }else{
                    logger.info("Unsupported provider");
                }
                


                // // logger.info(user.getAuthorities().toString());

                // String name = user.getAttribute("name").toString();
                // String email = user.getAttribute("email").toString();
                // String profile = user.getAttribute("picture").toString();

                // User user1 = new User();
                // user1.setName(name);
                // user1.setEmail(email);
                // user1.setEmailVerified(user.getAttribute("email_verified"));
                // user1.setAbout("Hye i am logged from google");
                // user1.setProfilePic(profile);
                // user1.setPassword("password");
                // user1.setProvider(Provider.GOOGLE);
                // user1.setProviderUserId(user.getAttribute("sub"));
                // user1.setRoleList(List.of(AppConstant.ROLE_USER));


                User user2 = userRepository.findByEmail(email).orElse(null);
                // System.out.println(user2);
                if(user2==null){
                    userRepository.save(user1);
                    logger.info("User saved.");
                }


                new DefaultRedirectStrategy().sendRedirect(request,response,"/user/profile");
            }

            

}
