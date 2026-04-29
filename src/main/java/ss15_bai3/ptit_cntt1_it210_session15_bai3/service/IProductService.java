package ss15_bai3.ptit_cntt1_it210_session15_bai3.service;




import org.springframework.data.domain.Page;
import ss15_bai3.ptit_cntt1_it210_session15_bai3.model.Order;
import ss15_bai3.ptit_cntt1_it210_session15_bai3.model.Product;

import java.util.List;

public interface IProductService {

    List<Product> getProductsByCategoryAndMaxPrice(String category, Double maxPrice);

    void cancelFraudulentOrder(Long orderId);

    Page<Order> getOrderHistory(
            Long userId,
            String status,
            int page,
            int size,
            String sortBy,
            String direction
    );
}