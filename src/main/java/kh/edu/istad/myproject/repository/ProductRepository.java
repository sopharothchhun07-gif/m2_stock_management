
package kh.edu.istad.myproject.repository;

import kh.edu.istad.myproject.model.Products;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Products, Long> {

}
