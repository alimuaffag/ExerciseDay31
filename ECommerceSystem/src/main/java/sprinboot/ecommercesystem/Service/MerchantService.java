package sprinboot.ecommercesystem.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sprinboot.ecommercesystem.Model.Merchant;
import sprinboot.ecommercesystem.Repository.MerchantRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MerchantService {

    private final MerchantRepository merchantRepository;

    public List<Merchant> getAllMerchants() {
        return merchantRepository.findAll();
    }

    public void addMerchant(Merchant merchant) {
        merchantRepository.save(merchant);
    }

    public Boolean updateMerchant(Integer id, Merchant merchant) {
        Merchant oldMerchant = merchantRepository.getById(id);
        if (oldMerchant == null) {
            return false;
        }
        oldMerchant.setName(merchant.getName());
        merchantRepository.save(oldMerchant);
        return true;
    }

    public Boolean deleteMerchant(Integer id) {
        Merchant merchant = merchantRepository.getById(id);
        if (merchant == null) {
            return false;
        }
        merchantRepository.delete(merchant);
        return true;
    }

    public Merchant getMerchantById(Integer id) {
        return merchantRepository.findById(id).orElse(null);
    }
}