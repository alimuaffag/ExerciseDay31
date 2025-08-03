package sprinboot.ecommercesystem.Controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;
import sprinboot.ecommercesystem.API.ApiResponse;
import sprinboot.ecommercesystem.Model.Product;
import sprinboot.ecommercesystem.Model.User;
import sprinboot.ecommercesystem.Service.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;


    @GetMapping("/get")
    public ResponseEntity<?> getAllUsers() {
        return ResponseEntity.status(200).body(userService.getAllUsers());
    }


    @PostMapping("/add")
    public ResponseEntity<?> addUser(@RequestBody @Valid User user, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        userService.addUser(user);
        return ResponseEntity.status(200).body(new ApiResponse("User added successfully"));
    }


    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Integer id, @RequestBody @Valid User user, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        boolean isUpdated = userService.updateUser(id, user);
        if (isUpdated) {
            return ResponseEntity.status(200).body(new ApiResponse("User updated successfully"));

        }
        return ResponseEntity.badRequest().body("User not found");
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id) {
        boolean isDeleted = userService.deleteUser(id);
        if (isDeleted) {
            return ResponseEntity.status(200).body(new ApiResponse("User deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("User not found"));
    }

    @PutMapping("/buy-product/{userId}/{productId}/{merchantId}")
    public ResponseEntity<?> buyProduct(@PathVariable Integer userId, @PathVariable Integer productId, @PathVariable Integer merchantId) {
        String message = userService.buyProduct(userId, productId, merchantId);
        if (message.equalsIgnoreCase("Payment done successfully")) {
            return ResponseEntity.status(200).body(new ApiResponse("Payment done successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse(message));
    }

    @GetMapping("/less-amount/{userId}")
    public ResponseEntity<?> lessUserAmount(@PathVariable Integer userId){
        List<Product> lessAmount = userService.searchByUserAmount(userId);
        if (lessAmount!=null){
            return ResponseEntity.status(200).body(lessAmount);
        }
        return ResponseEntity.status(400).body(new ApiResponse("User not found"));
    }

    @PutMapping("/add-balance/{userId}/{amount}")
    public ResponseEntity<?> addBalance(@PathVariable  Integer userId,@PathVariable Integer amount){
        boolean addBalance = userService.addBalance(userId,amount);
        if (addBalance){
            return ResponseEntity.status(200).body(new ApiResponse("Balance added successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("User not found"));
    }

    @PutMapping("/subscribe/{userId}")
    public ResponseEntity<?> subscribe(@PathVariable Integer userId){
        String message = userService.subscribe(userId);
        if (message.equalsIgnoreCase("User subscribed successfully")){
            return ResponseEntity.status(200).body(new ApiResponse(message));
        }
        return ResponseEntity.status(400).body(new ApiResponse(message));
    }

    @PutMapping("/return-warranty/{userId}")
    public ResponseEntity<?> returnProductIfUnderWarranty(@PathVariable Integer userId) {
        String result = userService.returnIfUnderWarranty(userId);

        if (result.startsWith("Return successful")) {
            return ResponseEntity.status(200).body(new ApiResponse(result));
        }
        return ResponseEntity.status(400).body(new ApiResponse(result));
    }
}

