package sprinboot.ecommercesystem.Controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;
import sprinboot.ecommercesystem.API.ApiResponse;
import sprinboot.ecommercesystem.Model.Product;
import sprinboot.ecommercesystem.Service.ProductService;


import java.util.List;

@RestController
@RequestMapping("/api/v1/product")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;


    @GetMapping("/get")
    public ResponseEntity<?> getAllProducts() {
        return ResponseEntity.status(200).body(productService.getAllProducts());
    }


    @PostMapping("/add")
    public ResponseEntity<?> addProduct(@Valid @RequestBody Product product, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        if (productService.addProduct(product)) {
            return ResponseEntity.status(200).body(new ApiResponse("New product added successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Cannot find category ID"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable Integer id, @Valid @RequestBody Product product, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        if (productService.updateProduct(id, product).equalsIgnoreCase("Product updated successfully")) {
            return ResponseEntity.status(200).body(new ApiResponse("Product updated successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse(productService.updateProduct(id, product)));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Integer id) {
        boolean isDeleted = productService.deleteProduct(id);
        if (isDeleted) {
            return ResponseEntity.status(200).body(new ApiResponse("Product deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Product not found"));
    }

    @GetMapping("/similar-category/{productId}")
    public ResponseEntity<?> similarCategoryAndLessPrice(@PathVariable Integer productId) {
        List<Product> similarAndLess = productService.similarCategoryAndLessPrice(productId);
        if (similarAndLess.isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("No similar category with lower or equal price"));
        }
        return ResponseEntity.status(200).body(similarAndLess);
    }

    @GetMapping("/top-sell")
    public ResponseEntity<?> getTopSellingProducts() {
        return ResponseEntity.status(200).body(productService.getTopSellingProducts());
    }

    @GetMapping("/get-expired")
    public ResponseEntity<?> getExpired() {
        List<Product> expiredList = productService.getExpiredProducts();
        if (expiredList.isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("There is no expired products"));
        }
        return ResponseEntity.status(200).body(expiredList);
    }
}

