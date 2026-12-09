package com.sneakerstore.repository;

import com.sneakerstore.entity.Customer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    boolean existsByCustomerCodeIgnoreCase(String customerCode);

    boolean existsByPhone(String phone);

    java.util.Optional<Customer> findByPhone(String phone);

    java.util.Optional<Customer> findByEmail(String email);

    java.util.Optional<Customer> findFirstByPhoneOrderByIdAsc(String phone);

    java.util.Optional<Customer> findFirstByEmailIgnoreCaseOrderByIdAsc(String email);

    java.util.Optional<Customer> findFirstByEmailIgnoreCaseAndDeletedFalseOrderByIdAsc(String email);

    List<Customer> findAllByPhone(String phone);

    List<Customer> findAllByEmailIgnoreCase(String email);

    boolean existsByEmail(String email);

    boolean existsByEmailIgnoreCaseAndDeletedFalse(String email);

    boolean existsByEmailIgnoreCaseAndIdNotAndDeletedFalse(String email, Long id);

    @Query("SELECT c FROM Customer c WHERE c.deleted = false AND " +
           "(:keyword IS NULL OR :keyword = '' OR LOWER(c.customerCode) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(c.fullName) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(c.phone) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(c.email) LIKE LOWER(CONCAT('%', :keyword, '%'))) " +
           "AND (:status IS NULL OR :status = '' OR c.status = :status)")
    Page<Customer> searchCustomers(@Param("keyword") String keyword,
                                   @Param("status") String status,
                                   Pageable pageable);

    @Query("SELECT c FROM Customer c WHERE c.deleted = false ORDER BY c.id DESC")
    List<Customer> findAllByOrderByIdDesc();
}

