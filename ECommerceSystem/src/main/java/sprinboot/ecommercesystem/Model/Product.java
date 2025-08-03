package sprinboot.ecommercesystem.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Name cannot be empty")
    @Size(min = 4, message = "Name must be more than 3 characters")
    @Column(columnDefinition = "varchar(30) not null")
    private String name;

    @NotNull(message = "Price cannot be null")
    @Positive(message = "Price must be a positive number")
    @Column(columnDefinition = "double not null")
    private Double price;

    @NotNull(message = "Category ID cannot be empty")
    @Column(columnDefinition = "varchar(20) not null")
    private Integer categoryID;

    @Column(columnDefinition = "int default 0")
    private int sellCount = 0;

    @Column(columnDefinition = "date")
    private LocalDate expiryDate;

    @Column(columnDefinition = "int")
    private int warrantyDays;
}
