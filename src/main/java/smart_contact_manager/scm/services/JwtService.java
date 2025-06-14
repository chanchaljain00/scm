package smart_contact_manager.scm.services;

import java.util.Date;
import java.util.function.Function;

import org.springframework.security.core.userdetails.UserDetails;

import io.jsonwebtoken.Claims;

public interface JwtService {

    public String generateToken(String email);
    public String extractUsername(String token);
    public Date extractExpiration(String token);
    public <T> T extractClaim(String token,Function<Claims,T> claimResolver);
    public Boolean ValidateToken(String token,UserDetails userdetails);
}
