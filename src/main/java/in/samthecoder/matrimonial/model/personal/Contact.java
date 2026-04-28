package in.samthecoder.matrimonial.model.personal;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Embeddable
public class Contact {
    private String name;
    private String relation;
    private String mobileNumber;
    private String address;
    private String emailId;
}
