package com.phamphu.saas.repository;

import com.phamphu.saas.modal.CustomerPointTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ICustomerPointTransactionRepository extends JpaRepository<CustomerPointTransaction, Long> {
}
