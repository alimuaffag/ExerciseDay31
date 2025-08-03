package sprinboot.ecommercesystem.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class MerchantStock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "Product ID cannot be empty")
    @Column(columnDefinition = "int not null")
    private Integer productid;

    @NotNull(message = "Merchant ID cannot be empty")
    @Column(columnDefinition = "int not null")
    private Integer merchantid;

    @NotNull(message = "Stock cannot be null")
    @Min(value = 11, message = "Stock must be more than 10 at start")
    @Column(columnDefinition = "int not null")
    private Integer stock;
}
