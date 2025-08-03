package sprinboot.ecommercesystem.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Username cannot be empty")
    @Size(min = 6, message = "Username must be more than 5 characters")
    @Column(columnDefinition = "varchar(30) not null")
    private String username;

    @NotEmpty(message = "Password cannot be empty")
    @Size(min = 7, message = "Password must be more than 6 characters")
    @Pattern(regexp = "^(?=.*[a-zA-Z])(?=.*\\d).+$", message = "Password must contain characters and digits")
    @Column(columnDefinition = "varchar(100) not null")
    private String password;

    @NotEmpty(message = "Email cannot be empty")
    @Email(message = "Invalid email format")
    @Column(columnDefinition = "varchar(100) not null unique")
    private String email;

    @NotEmpty(message = "Role cannot be empty")
    @Pattern(regexp = "^(Admin|Customer)$", message = "Role must be either Admin or Customer")
    @Column(columnDefinition = "varchar(20) not null")
    private String role;

    @NotNull(message = "Balance cannot be null")
    @Positive(message = "Balance must be a positive number")
    @Column(columnDefinition = "double not null")
    private Double balance;

    @Column(columnDefinition = "boolean default false")
    private boolean subscribed = false;

    @Column(columnDefinition = "date")
    private LocalDate lastPurchasedAt;

    @Column(columnDefinition = "varchar(20)")
    private Integer lastPurchasedProductId;

    @Column(columnDefinition = "double")
    private double lastPurchaseAmount;
}
