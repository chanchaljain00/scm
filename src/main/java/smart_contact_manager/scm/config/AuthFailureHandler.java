package smart_contact_manager.scm.config;

import java.io.IOException;

import org.springframework.security.authentication.DisabledException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.stereotype.Component;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import smart_contact_manager.scm.helpers.Message;
import smart_contact_manager.scm.helpers.MessageType;

@Component
public class AuthFailureHandler implements AuthenticationFailureHandler {

    @Override
    public void onAuthenticationFailure(HttpServletRequest request, HttpServletResponse response,
            AuthenticationException exception) throws IOException, ServletException {
                if(exception instanceof DisabledException){
                    HttpSession session = request.getSession();
                    Message message = Message.builder().content("User is disabled,Email verification link has been sent on your email id.")
                    .type(MessageType.red).build();
                    session.setAttribute("message", message);
                }
                response.sendRedirect("/login?error=true");
    }

}
