package api.dto;


import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class UserRequest {
    @NotBlank(message = "First name is mandatory")
    private String firstName;

    @NotBlank(message = "Last name is mandatory")
    private String lastName;

    @Email(message = "Email should be valid")
    @NotBlank(message = "Email is mandatory")
    private String email;

    @NotNull(message = "Salary base is mandatory")
    @DecimalMin(value = "0.0", inclusive = true, message = "Salary must be >= 0")
    @DecimalMax(value = "15000000.0", inclusive = true, message = "Salary must be <= 15000000")
    private BigDecimal salaryBase;

    @NotNull(message = "Date of birth is mandatory")
    private LocalDate dateOfBirth;
}
