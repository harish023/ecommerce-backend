package learn_ecommerce_backend.ecommerce_backend.repository;

import learn_ecommerce_backend.ecommerce_backend.entity.Cart;
import learn_ecommerce_backend.ecommerce_backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {

    Optional<Cart> findByUser(User user);
}
