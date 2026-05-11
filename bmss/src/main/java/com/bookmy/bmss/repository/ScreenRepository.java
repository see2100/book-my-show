package com.bookmy.bmss.repository;

import com.bookmy.bmss.model.Booking;
import com.bookmy.bmss.model.Screen;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository

public interface ScreenRepository extends JpaRepository<Screen,Long> {

    List<Screen> findByTheaterId(Long theaterId);



   // Optional<Booking> findByBookingNumber(String bookingNumber);

  //  List<Booking> findByShowId(Long id);

}
