package sprinboot.ecommercesystem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sprinboot.ecommercesystem.Model.MerchantStock;

public interface MerchantStockRepository extends JpaRepository<MerchantStock,Integer> {
}
