package sprinboot.ecommercesystem.Service;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sprinboot.ecommercesystem.Model.Product;
import sprinboot.ecommercesystem.Repository.ProductRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryService categoryService;

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public boolean addProduct(Product product) {
        if (categoryService.getCategoryById(product.getCategoryID()) == null) {
            return false;
        }
        productRepository.save(product);
        return true;
    }

    public String updateProduct(Integer id, Product updatedProduct) {
        if (categoryService.getCategoryById(updatedProduct.getCategoryID()) == null) {
            return "Cannot find category ID";
        }

        Product oldProduct = productRepository.getById(id);
        if (oldProduct == null) {
            return "Product not found";
        }

        oldProduct.setName(updatedProduct.getName());
        oldProduct.setPrice(updatedProduct.getPrice());
        oldProduct.setCategoryID(updatedProduct.getCategoryID());
        oldProduct.setExpiryDate(updatedProduct.getExpiryDate());
        oldProduct.setSellCount(updatedProduct.getSellCount());
        productRepository.save(oldProduct);
        return "Product updated successfully";
    }

    public boolean deleteProduct(Integer id) {
        Product product = productRepository.getById(id);
        if (product == null) {
            return false;
        }
        productRepository.delete(product);
        return true;
    }

    public Product getProductById(Integer id) {
        return productRepository.findById(id).orElse(null);
    }

    public List<Product> similarCategoryAndLessPrice(Integer productId) {
        Product target = getProductById(productId);
        List<Product> result = new ArrayList<>();

        if (target == null) return result;

        for (Product product : productRepository.findAll()) {
            if (target.getCategoryID().equals(product.getCategoryID())
                    && target.getPrice() >= product.getPrice()) {
                result.add(product);
            }
        }

        return result;
    }

    public List<Product> getTopSellingProducts() {
        List<Product> products = productRepository.findAll();
        products.sort((a, b) -> b.getSellCount() - a.getSellCount());
        return products;
    }

    public List<Product> getExpiredProducts() {
        List<Product> expired = new ArrayList<>();
        for (Product product : productRepository.findAll()) {
            if (product.getExpiryDate() != null && product.getExpiryDate().isBefore(LocalDate.now())) {
                expired.add(product);
            }
        }
        return expired;
    }
}
