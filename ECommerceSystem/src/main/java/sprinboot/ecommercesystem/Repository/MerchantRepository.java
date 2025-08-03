package sprinboot.ecommercesystem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sprinboot.ecommercesystem.Model.Merchant;

public interface MerchantRepository extends JpaRepository<Merchant,Integer> {
}
