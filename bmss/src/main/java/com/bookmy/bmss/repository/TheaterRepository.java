package com.bookmy.bmss.repository;

import com.bookmy.bmss.model.Show;
import com.bookmy.bmss.model.Theater;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;


@Repository

public interface TheaterRepository extends JpaRepository<Theater,Long> {

    List<Show> findByShowId(String city);

   // List<Show> findByScreenId(Long screenId);

    //List<Show> findByStartTimeBetween(LocalDateTime start,LocalDateTime end);

    //List<Show> findByMovie_IdAndScreen_Theater_City(Long movieId,String city);





   // Optional<Booking> findByBookingNumber(String bookingNumber);

    //List<Booking> findByShowId(Long id);

}
