package smart_contact_manager.scm.forms;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserForm {
    
    @NotBlank(message = "Email can not ne blank")
    @Email(message = "Please enter valid email id")
    @Column(unique=true,nullable=false)
    private String email;

    @NotBlank(message="Name can not be empty.")
    private String name;

    @Size(min=8,max=12,message = "Invalid contact number")
    @NotBlank(message = "Contact number can not be empty")
    private String phone;
    private String about;

    @NotBlank(message="Password can not be empty")
    @Size(min=8,message="Password should have minimum 8 length")
    private String password;
}
