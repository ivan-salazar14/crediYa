package co.com.crediya.model.user;
import lombok.Builder;
import java.math.BigInteger;
import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Getter;
//import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.validation.constraints.Min;
import javax.validation.constraints.Max;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Past;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;
import javax.validation.constraints.Email;

@Getter
@Setter
//@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class User {
    private BigInteger id;
    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    private String name;
    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    private String email;   
    @NotNull(message = "Date of birth is required")
    @Past(message = "Date of birth must be in the past")
    private Date datebirth;
    @NotBlank(message = "Phone is required")
    @Pattern(regexp = "^\\+?[0-9]{10,15}$", message = "Phone number must be between 10 and 15 digits")
    private String phone;
    @NotBlank(message = "Address is required")
    private String address;
    @NotNull(message = "Salary base is required")
    @Min(value = 0, message = "Base salary must be at least 0")
    @Max(value = 15000000, message = "Base salary must not exceed 15,000,000")
    private Long salary_base;  

    public User() {
        this.id = BigInteger.ZERO;
        this.name = "";
        this.email = "";
        this.datebirth = new Date();
        this.phone = "";
        this.address = "";
        this.salary_base = 0L;
    }
}
