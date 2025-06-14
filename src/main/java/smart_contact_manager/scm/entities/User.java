package smart_contact_manager.scm.entities;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

// import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AccessLevel;

// import com.smart.validation.UniqueEmail;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Data
@Table(name="users")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User implements UserDetails {
    
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    private String name;
    private String email;

    @Getter(value=AccessLevel.NONE)
    private String password;
    
    @Builder.Default
    @Column(columnDefinition = "BOOLEAN")
    @Getter(value=AccessLevel.NONE)
    private boolean enabled=true;

    @Override
    public String getPassword() {
        return this.password;
    }


    private String profilePic;
    @Column(length=500)
    private String about;
    private String phone;

    @Override
    public boolean isEnabled() {
        return this.enabled;
    }


    @Builder.Default
    @Column(columnDefinition = "BOOLEAN")
    private boolean emailVerified=false;

    @Builder.Default
    @Column(columnDefinition = "BOOLEAN")   
    private boolean phoneVerified=false;

    @Builder.Default
    @Enumerated(value = EnumType.STRING)
    private Provider provider=Provider.SELF;
    private String providerUserId;


    @Builder.Default
    @OneToMany(cascade = CascadeType.ALL,fetch=FetchType.EAGER,mappedBy = "user",orphanRemoval = true)
    // @JsonManagedReference
    private List<Contact> contacts = new ArrayList<>();

    @ElementCollection(fetch=FetchType.EAGER)
    private List<String> roleList = new ArrayList<>();

    private String emailToken;


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        Collection<SimpleGrantedAuthority> roles = roleList.stream().map(role->new SimpleGrantedAuthority(role))
        .collect(Collectors.toList());
        return roles;
    }


    @Override
    public String getUsername() {
        return this.email;
    }


    @Override
    public boolean isAccountNonExpired() {
        return true;
    }


    @Override
    public boolean isAccountNonLocked() {
        return true;
    }


    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    
}
