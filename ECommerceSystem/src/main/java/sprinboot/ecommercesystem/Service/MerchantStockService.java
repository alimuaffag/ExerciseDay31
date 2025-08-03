package sprinboot.ecommercesystem.Service;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sprinboot.ecommercesystem.Model.MerchantStock;
import sprinboot.ecommercesystem.Repository.MerchantStockRepository;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MerchantStockService {

    private final MerchantStockRepository merchantStockRepository;
    private final ProductService productService;
    private final MerchantService merchantService;

    public List<MerchantStock> getAllMerchantStocks() {
        return merchantStockRepository.findAll();
    }

    public String addMerchantStock(MerchantStock merchantStock) {
        if (productService.getProductById(merchantStock.getProductid()) == null) {
            return "Cannot find product ID";
        }
        if (merchantService.getMerchantById(merchantStock.getMerchantid()) == null) {
            return "Cannot find merchant ID";
        }
        merchantStockRepository.save(merchantStock);
        return "Merchant stock added successfully";
    }

    public String updateMerchantStock(Integer id, MerchantStock updatedStock) {
        if (productService.getProductById(updatedStock.getProductid()) == null) {
            return "Cannot find product ID";
        }
        if (merchantService.getMerchantById(updatedStock.getMerchantid()) == null) {
            return "Cannot find merchant ID";
        }
        MerchantStock oldStock = merchantStockRepository.getById(id);
        if (oldStock == null) {
            return "Stock not found";
        }
        oldStock.setProductid(updatedStock.getProductid());
        oldStock.setMerchantid(updatedStock.getMerchantid());
        oldStock.setStock(updatedStock.getStock());
        merchantStockRepository.save(oldStock);
        return "Stock updated successfully";
    }

    public boolean deleteMerchantStock(Integer id) {
        MerchantStock stock = merchantStockRepository.getById(id);
        if (stock == null) {
            return false;
        }
        merchantStockRepository.delete(stock);
        return true;
    }

    public MerchantStock getStockById(Integer id) {
        return merchantStockRepository.findById(id).orElse(null);
    }

    public String addStock(Integer productId, Integer merchantId, int amount) {
        if (productService.getProductById(productId) == null) {
            return "Cannot find product ID";
        }

        if (merchantService.getMerchantById(merchantId) == null) {
            return "Cannot find merchant ID";
        }

        if (amount <= 0) {
            return "Amount must be greater than 0";
        }


        List<MerchantStock> stocks = merchantStockRepository.findAll();

        for (MerchantStock stock : stocks) {
            if (stock.getProductid() == productId &&
                    stock.getMerchantid() == merchantId) {

                stock.setStock(stock.getStock() + amount);
                merchantStockRepository.save(stock);
                return "Stock increased successfully";
            }
        }

        return "Merchant stock not found to add more stock";
    }
    public MerchantStock getMerchantStock(Integer productId, Integer merchantId) {
        List<MerchantStock> stocks = merchantStockRepository.findAll();
        for (MerchantStock stock : stocks) {
            if (stock.getProductid()==productId &&
                    stock.getMerchantid()==merchantId) {
                return stock;
            }
        }
        return null;
    }


    public List<MerchantStock> getStocksFromHighestQuantity(Integer merchantId) {
        List<MerchantStock> allStocks = merchantStockRepository.findAll();
        List<MerchantStock> result = new ArrayList<>();

        for (MerchantStock stock : allStocks) {
            if (stock.getMerchantid() == merchantId) {
                result.add(stock);
            }
        }

        result.sort((a, b) -> b.getStock() - a.getStock()); // descending order
        return result;
    }


}
