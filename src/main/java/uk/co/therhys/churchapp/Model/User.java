package uk.co.therhys.churchapp.Model;

import jakarta.persistence.*;
import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Entity
@Table(name="AppUser")
public class User implements UserDetails {

    @Id
    @Getter
    private String username;

    @Column
    @Getter
    private String password;

    @Column
    @Getter
    private String role;

    public User() {

    }

    public User(String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of (
                new SimpleGrantedAuthority("ROLE_"+role)
        );
    }
}
