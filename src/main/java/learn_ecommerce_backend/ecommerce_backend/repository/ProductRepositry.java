package learn_ecommerce_backend.ecommerce_backend.repository;

import learn_ecommerce_backend.ecommerce_backend.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepositry extends JpaRepository<Product, Long> {
}
