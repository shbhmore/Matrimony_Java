package in.samthecoder.matrimonial.model.context;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class JwtResponse {
    private String token;
    private Long id;
    private String firstName;
    private String email;

    public JwtResponse(String token, Long id, String firstName, String email) {
        this.token = token;
        this.id = id;
        this.firstName = firstName;
        this.email = email;
    }
}
