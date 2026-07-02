package com.phamphu.saas.repository;

import com.phamphu.saas.modal.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IUserRepository extends JpaRepository<User, Long> {
    @Query("select u from User u join fetch u.userRoles ur join fetch ur.role where u.email = :email")
    Optional<User> findByEmail(String email);

    @Query("select u from User u join u.userRoles ur join ur.role r where u.store.id = :storeId and r.name = :name")
    List<User> findByStoreIdAndRoleName(Long storeId, String name);

    @Query("select u from User u join u.userRoles ur join ur.role r where u.branch.id = :branchId and r.name = :name")
    List<User> findByBranchIdAndRoleName(Long branchId, String name);
}
