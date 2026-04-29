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

@Repository
@Transactional
public interface IOrderRepository extends JpaRepository<Order, Long> {

    @Modifying
    @Query("""
        UPDATE Order o
        SET o.status = 'CANCELLED'
        WHERE o.orderId = :orderId AND o.status <> 'DELIVERED'
    """)
    int cancelFraudulentOrder(@Param("orderId") Long orderId);


    // Xử lý phân trang & sap xep
    Page<Order> findByUserId(Long userId, Pageable pageable);

    Page<Order> findByUserIdAndStatus(Long userId, String status, Pageable pageable);
}
