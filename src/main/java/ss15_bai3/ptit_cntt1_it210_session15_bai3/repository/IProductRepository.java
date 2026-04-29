package ss15_bai3.ptit_cntt1_it210_session15_bai3.repository;

import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ss15_bai3.ptit_cntt1_it210_session15_bai3.model.Order;
import ss15_bai3.ptit_cntt1_it210_session15_bai3.model.Product;


import java.util.List;

@Repository

@Transactional
public interface IProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCategoryAndPriceLessThanEqualAndStockQuantityGreaterThan(
            String category,
            Double maxPrice,
            Integer stockQuantity
    );


}
