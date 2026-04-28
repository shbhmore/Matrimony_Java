package in.samthecoder.matrimonial.services;

import com.fasterxml.jackson.annotation.JsonIgnore;
import in.samthecoder.matrimonial.model.context.User;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import java.util.Collection;
import java.util.Collections;

public class UserDetailsImpl implements UserDetails {
    private Long id;
    private String firstName;
    private String email;

    @JsonIgnore
    private String password;

    private boolean enabled;
    private boolean accountNonLocked;
    private boolean accountNonExpired;
    private boolean credentialsNonExpired;

    public UserDetailsImpl(Long userId, @NotBlank String firstName, @NotBlank @Email String email,
                           @NotBlank String password, boolean enabled, boolean accountNonLocked,
                           boolean accountNonExpired, boolean credentialsNonExpired) {
        this.id = id;
        this.firstName = firstName;
        this.email = email;
        this.password = password;
        this.enabled=enabled;
        this.accountNonLocked=accountNonLocked;
        this.accountNonExpired=accountNonExpired;
        this.credentialsNonExpired=credentialsNonExpired;
    }

    public static UserDetailsImpl build(User user) {
        return new UserDetailsImpl(
                user.getUserId(),
                user.getFirstName(),
                user.getEmail(),
                user.getPassword(),
                user.isEnabled(),           // Real logic from DB
                user.isAccountNonLocked(),   // Real logic from DB
                user.isAccountNonExpired(),
                user.isCredentialsNonExpired()
        );
    }


    // --- REQUIRED INTERFACE METHODS ---

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // For now, we return an empty list.
        // If you add roles later, you would convert them to SimpleGrantedAuthority here.
        return Collections.emptyList();
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return email; // We use email as the unique identifier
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

    @Override
    public boolean isEnabled() {
        return true;
    }

    // --- CUSTOM GETTERS FOR SAM'S FRONTEND ---

    public Long getId() { return id; }
    public String getFirstName() { return firstName; }
}