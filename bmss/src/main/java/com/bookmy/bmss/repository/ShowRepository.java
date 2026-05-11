package com.bookmy.bmss.repository;

import com.bookmy.bmss.model.Booking;
import com.bookmy.bmss.model.Show;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;


@Repository

public interface ShowRepository extends JpaRepository<Show,Long> {

    List<Show> findByMovieId(Long movieId);

    List<Show> findByScreenId(Long screenId);

    List<Show> findByStartTimeBetween(LocalDateTime start,LocalDateTime end);

    List<Show> findByMovie_IdAndScreen_Theater_City(Long movieId,String city);





   // Optional<Booking> findByBookingNumber(String bookingNumber);

    //List<Booking> findByShowId(Long id);

}
