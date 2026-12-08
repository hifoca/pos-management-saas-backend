package com.phamphu.saas.repository;

import com.phamphu.saas.enums.SubscriptionStatus;
import com.phamphu.saas.modal.Subscription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ISubscriptionRepository extends JpaRepository<Subscription, Long> {
    boolean existsByStoreIdAndStatus(Long storeId, SubscriptionStatus subscriptionStatus);

    @Query("""

    select s  from Subscription s join fetch s.store  where s.store.id = : storeId and s.status = :status 

""")
    Optional<Subscription> findByStoreIdAndStatus(Long storeId, SubscriptionStatus status);
}
