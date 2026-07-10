package com.phamphu.saas.repository;

import com.phamphu.saas.enums.StoreStatus;
import com.phamphu.saas.enums.StoreType;
import com.phamphu.saas.modal.Store;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IStoreRepository extends JpaRepository<Store, Long> {
    @Query("select s from Store s JOIN FETCH s.storeOwner where s.id = :id")
    Optional<Store> findById(Long id);

    @Query("""
        select s from Store s
        where (: keyword is null OR lower(s.brand) like concat ("%", lower(:keyword), "%"))
        and (:storeStatus is null OR s.status = :storeStatus)
        and (:storeType is null OR s.storeType = :storeType)
        """)
    Page<Store> search(String keyword, StoreStatus storeStatus, StoreType storeType, Pageable pageable);



}
