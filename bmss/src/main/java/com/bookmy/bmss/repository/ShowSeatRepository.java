package com.bookmy.bmss.repository;

import com.bookmy.bmss.model.Booking;
import com.bookmy.bmss.model.Show;
import com.bookmy.bmss.model.ShowSeat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;


@Repository

public interface ShowSeatRepository extends JpaRepository<ShowSeat,Long> {

    List<ShowSeat> findByShowId(Long movieId);

    List<ShowSeat> findByShowId(Long showId,String status);

  //  List<Show> findByStartTimeBetween(LocalDateTime start,LocalDateTime end);

    //List<Show> findByMovie_IdAndScreen_Theater_City(Long movieId,String city);





   // Optional<Booking> findByBookingNumber(String bookingNumber);

    //List<Booking> findByShowId(Long id);

}
