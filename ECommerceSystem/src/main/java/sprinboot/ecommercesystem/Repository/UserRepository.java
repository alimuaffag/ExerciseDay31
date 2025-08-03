package sprinboot.ecommercesystem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sprinboot.ecommercesystem.Model.User;

public interface UserRepository extends JpaRepository<User,Integer> {
}
