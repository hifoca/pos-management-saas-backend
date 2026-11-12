package com.phamphu.saas.repository;

import com.phamphu.saas.modal.Customer;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ICustomerRepository extends JpaRepository<Customer, Long> {
    List<Customer> findByStoreId(Long storeId);

    @Query("""
            SELECT c FROM Customer c
            JOIN c.store s
            WHERE s.id = :storeId
            AND (:phone IS NULL OR c.phone LIKE CONCAT('%', :phone, '%'))
            ORDER BY c.createdAt DESC
            """)
    List<Customer> searchByStoreIdAndPhone(@Param("storeId") Long storeId,
                                           @Param("phone") String phone,
                                           Pageable pageable);

    Optional<Customer> findByIdAndStoreId(Long storeId, Long customerId);

    @Modifying
    @Query("update Customer c set c.points = c.points - (:point + 10) where c.id = :customerId")
    void redeemCustomerPoints(@Param("customerId") Long customerId, @Param("point") Integer point);
}
