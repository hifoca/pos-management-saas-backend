package com.phamphu.saas.repository;

import com.phamphu.saas.dto.response.ProductDTO;
import com.phamphu.saas.modal.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IProductRepository extends JpaRepository<Product, Long> {


    @Query("""
    select  p.id,
            p.name,
            p.description,
            p.mrp,
            p.sellingPrice,
            p.image,
            i.quantity\s
    from Product p join p.category c join p.store s  join p.inventoryList i join i.branch b \s
    where (:keyword is null or lower(p.name) like concat ("%", lower(:keyword), "%")) and (:category is null or lower(c.name) = lower(:category)) and (s.id = :storeId) and (b.id = :branchId)\s""")
    Page<ProductDTO> search(String keyword, String category, Long storeId, Long branchId, Pageable pageable);

    @Query("select p from Product p join fetch p.store where p.id = :productId")
    Optional<Product> findById(@Param("productId") Long productId);

}
