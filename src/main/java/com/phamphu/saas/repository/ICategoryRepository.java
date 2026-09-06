package com.phamphu.saas.repository;

import com.phamphu.saas.modal.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ICategoryRepository extends JpaRepository<Category, Long> {

    @Query("select c from Category c join c.store s where s.id = :storeId")
    List<Category> getCategoryListByStoreId(Long storeId);
}
