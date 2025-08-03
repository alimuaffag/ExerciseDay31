package sprinboot.ecommercesystem.Controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;
import sprinboot.ecommercesystem.API.ApiResponse;
import sprinboot.ecommercesystem.Model.MerchantStock;
import sprinboot.ecommercesystem.Service.MerchantStockService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/stock")
@RequiredArgsConstructor
public class MerchantStockController {

    private final MerchantStockService merchantStockService;


    @GetMapping("/get")
    public ResponseEntity<?> getAllStocks() {
        return ResponseEntity.status(200).body(merchantStockService.getAllMerchantStocks());
    }


    @PostMapping("/add")
    public ResponseEntity<?> addStock(@RequestBody @Valid MerchantStock merchantStock, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        if (merchantStockService.addMerchantStock(merchantStock).equalsIgnoreCase("Merchant stock added successfully")) {
            return ResponseEntity.status(200).body(new ApiResponse("Merchant stock added successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse(merchantStockService.addMerchantStock(merchantStock)));
    }


    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateStock(@PathVariable Integer id, @RequestBody @Valid MerchantStock stock, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        if (merchantStockService.updateMerchantStock(id, stock).equalsIgnoreCase("Stock updated successfully")) {
            return ResponseEntity.status(200).body(new ApiResponse("Stock updated successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse(merchantStockService.updateMerchantStock(id, stock)));
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteStock(@PathVariable Integer id) {
        boolean isDeleted = merchantStockService.deleteMerchantStock(id);
        if (isDeleted) {
            return ResponseEntity.status(200).body(new ApiResponse("Stock deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Stock not found"));
    }


    @PutMapping("/add-stock/{productId}/{merchantId}/{amount}")
    public ResponseEntity<?> addMoreStock(
            @PathVariable Integer productId,
            @PathVariable Integer merchantId,
            @PathVariable int amount) {

        String message = merchantStockService.addStock(productId, merchantId, amount);
        if (message.equalsIgnoreCase("Added more stock done successfully")) {
            return ResponseEntity.status(200).body(new ApiResponse("Added more stock done successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse(message));
    }

    @GetMapping("/sorted-by-quantity/{merchantId}")
    public ResponseEntity<?> getStocksFromHighestQuantity(@PathVariable Integer merchantId) {
        List<MerchantStock> sortedByQuantity = merchantStockService.getStocksFromHighestQuantity(merchantId);
        if (sortedByQuantity.isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("Selected merchant not found"));
        }
        return ResponseEntity.status(200).body(sortedByQuantity);
    }
}

