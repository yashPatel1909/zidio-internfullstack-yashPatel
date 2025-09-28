package com.zidio.repository;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.zidio.entity.Payment;

@Repository
public interface PaymentRepository extends JpaRepository<Payment,Long>  {
    Optional<Payment> findByTransactionId(String transactionId);

}
