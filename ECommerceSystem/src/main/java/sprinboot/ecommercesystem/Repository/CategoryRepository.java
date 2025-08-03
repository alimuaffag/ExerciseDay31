package sprinboot.ecommercesystem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sprinboot.ecommercesystem.Model.Category;

public interface CategoryRepository extends JpaRepository<Category,Integer> {
}
