package smart_contact_manager.scm.forms;


import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContactForm {

    @NotBlank(message = "Name can not be blank")
    private String name;
    @NotBlank(message="Email can not be blank")
    @Email(message = "Please enter valid email")
    private String email;

    @Pattern(regexp="^[0-9]{10}$",message = "Invalid contact no")
    @NotBlank(message = "Contact no can not be blank")
    private String phone;

    @NotBlank(message = "Address is required")
    private String address;
    private String description;
    private MultipartFile picture;
    private String website;
    private String linkedin;
    private boolean favourite; 

    private String profile;


}
