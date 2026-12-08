package com.phamphu.saas.repository;

import com.phamphu.saas.modal.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface IIventoryRepository extends JpaRepository<Inventory, Long> {
    /**Trường hợp đang chờ thanh toán nên phải giữ chỗ  */
    @Modifying
    @Query("""
    update Inventory i
    set i.reservedQuantity = i.reservedQuantity + :quantity
    where i.branch.id = :branchId
      and i.product.id = :productId
      and i.quantity - i.reservedQuantity >= :quantity
    """)
    int reserveStock(@Param("productId") Long productId,
                     @Param("branchId") Long branchId,
                     @Param("quantity") Integer quantity);

    /**Trường hợp khi thanh toán QR thành công */
    @Modifying
    @Query(value = """
        UPDATE inventories i 
        JOIN order_item oi on i.product_id = oi.product_id
        SET i.reserved_quantity = i.reserved_quantity - oi.quantity, i.quantity = i.quantity - oi.quantity
        WHERE i.branch_id = :branchId
        AND oi.order_id = :orderId
""", nativeQuery = true)
    void confirmStock(@Param("orderId") Long orderId,
                      @Param("branchId") Long branchId);


    /**Trường hợp hủy đơn hàng */

    @Modifying
    @Query(value = """
    UPDATE inventories i
    JOIN order_item oi ON i.product_id = oi.product_id
    SET i.reserved_quantity = i.reserved_quantity - oi.quantity
    WHERE i.branch_id = :branchId
      AND oi.order_id = :orderId
""", nativeQuery = true)

    void releaseStock(@Param("orderId") Long orderId,
                      @Param("branchId") Long branchId);


}
