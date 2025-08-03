package sprinboot.ecommercesystem.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sprinboot.ecommercesystem.Model.Merchant;
import sprinboot.ecommercesystem.Model.MerchantStock;
import sprinboot.ecommercesystem.Model.Product;
import sprinboot.ecommercesystem.Model.User;
import sprinboot.ecommercesystem.Repository.UserRepository;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;


@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final ProductService productService;
    private final MerchantService merchantService;
    private final MerchantStockService merchantStockService;


    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public void addUser(User user) {
        userRepository.save(user);
    }

    public boolean updateUser(Integer id, User user) {
        User oldUser = userRepository.getById(id);
        if (oldUser == null) {
            return false;
        }

        oldUser.setUsername(user.getUsername());
        oldUser.setPassword(user.getPassword());
        oldUser.setEmail(user.getEmail());
        oldUser.setRole(user.getRole());
        oldUser.setBalance(user.getBalance());
        userRepository.save(oldUser);
        return true;
    }

    public boolean deleteUser(Integer id) {
        User user = userRepository.getById(id);
        if (user == null) return false;

        userRepository.delete(user);
        return true;
    }

    public User getUserById(Integer id) {
        return userRepository.findById(id).orElse(null);
    }

    public String buyProduct(Integer userId, Integer productId, Integer merchantId) {
        User user = getUserById(userId);
        if (user == null) return "User not found";

        Product product = productService.getProductById(productId);
        if (product == null) return "Product not found";

        Merchant merchant = merchantService.getMerchantById(merchantId);
        if (merchant == null) return "Merchant not found";

        MerchantStock stock = merchantStockService.getMerchantStock(productId, merchantId);
        if (stock == null || stock.getStock() <= 0) return "Product not available in merchant stock";

        if (product.getExpiryDate() != null && product.getExpiryDate().isBefore(LocalDate.now()))
            return "Product is expired";

        double finalPrice = user.isSubscribed() ? product.getPrice() * 0.5 : product.getPrice();
        if (user.getBalance() < finalPrice) return "Insufficient balance";

        user.setLastPurchasedProductId(productId);
        user.setLastPurchasedAt(LocalDate.now());
        user.setLastPurchaseAmount(finalPrice);
        product.setSellCount(product.getSellCount() + 1);
        stock.setStock(stock.getStock() - 1);
        user.setBalance(user.getBalance() - finalPrice);

        userRepository.save(user);
        return "Payment done successfully";
    }

    public List<Product> searchByUserAmount(Integer userId) {
        User user = getUserById(userId);
        if (user == null) return null;

        List<Product> availableProducts = productService.getAllProducts();
        List<Product> result = new ArrayList<>();

        for (Product product : availableProducts) {
            if (user.getBalance() >= product.getPrice()) {
                result.add(product);
            }
        }
        return result;
    }

    public boolean addBalance(Integer userId, Integer amount) {
        User user = getUserById(userId);
        if (user == null) return false;

        user.setBalance(user.getBalance() + amount);
        userRepository.save(user);
        return true;
    }

    public String subscribe(Integer userId) {
        User user = getUserById(userId);
        if (user == null) return "User not found";

        if (user.isSubscribed()) return "User is already subscribed";
        if (user.getBalance() < 100) return "Insufficient balance";

        user.setSubscribed(true);
        user.setBalance(user.getBalance() - 100);
        userRepository.save(user);
        return "User subscribed successfully";
    }

    public String returnIfUnderWarranty(Integer userId) {
        User user = getUserById(userId);
        if (user == null) return "User not found";

        Integer productId = user.getLastPurchasedProductId();
        if (productId == null) return "No recent purchase to return";

        Product product = productService.getProductById(productId);
        if (product == null) return "Product not found";

        LocalDate purchaseDate = user.getLastPurchasedAt();
        if (purchaseDate == null) return "Purchase date missing";

        long daysSincePurchase = ChronoUnit.DAYS.between(purchaseDate, LocalDate.now());
        if (daysSincePurchase > product.getWarrantyDays()) {
            return "Warranty expired! Cannot return the product";
        }

        user.setBalance(user.getBalance() + user.getLastPurchaseAmount());
        user.setLastPurchasedProductId(null);
        user.setLastPurchasedAt(null);
        user.setLastPurchaseAmount(0.0);
        userRepository.save(user);

        return "Return successful! Amount refunded. Warranty still valid (" +
                (product.getWarrantyDays() - daysSincePurchase) + " days left)";
    }
}
