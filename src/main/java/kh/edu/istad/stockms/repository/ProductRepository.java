package kh.edu.istad.restapi.repository;

import kh.edu.istad.restapi.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    @Query("""
        SELECT p 
        FROM Product AS p
        WHERE p.isAvailable = ?1 AND p.quantity > ?2
    """)
    List<Product> findAvailableProducts(Boolean isAvailable, Integer quantity);
}
