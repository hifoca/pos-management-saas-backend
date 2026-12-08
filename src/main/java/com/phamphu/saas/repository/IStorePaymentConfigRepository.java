package com.phamphu.saas.repository;

import com.phamphu.saas.modal.Store;
import com.phamphu.saas.modal.StorePaymentConfig;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IStorePaymentConfigRepository extends JpaRepository<StorePaymentConfig, Long> {
    Optional<StorePaymentConfig> findByStoreId(Long storeId);

    Optional<StorePaymentConfig> findByAccountNumber(String accountNumber);

    Optional<StorePaymentConfig> findByStore(Store store);

}
