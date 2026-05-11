package com.bookmy.bmss.repository;

import com.bookmy.bmss.model.Booking;
import com.bookmy.bmss.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository

public interface PaymentRepository extends JpaRepository<Payment,Long> {

   // List<Booking> findByUserId(Long userId);



    Optional<Payment> findByTransactionId(String transactionId);

   // List<Booking> findByShowId(Long id);

}
