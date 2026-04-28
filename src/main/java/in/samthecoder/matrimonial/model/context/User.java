package in.samthecoder.matrimonial.model.context;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "users", uniqueConstraints = { @UniqueConstraint(columnNames = "email") })
@Data
@NoArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    @NotBlank
    @Email
    private String email;

    @NotBlank
    private String password; // This will be the BCrypt hashed version

    @NotBlank
    private String firstName;

    private String lastName;

    // Optional: Link to their Biodata if they have created one
    private Long biodataId;

    private boolean enabled = true;       // Set to false if they haven't verified email
    private boolean accountNonLocked = true; // Set to false if they failed login 5 times
    private boolean accountNonExpired = true;
    private boolean credentialsNonExpired = true;
}
