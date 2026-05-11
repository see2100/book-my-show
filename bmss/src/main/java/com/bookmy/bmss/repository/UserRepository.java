package com.bookmy.bmss.repository;

import com.bookmy.bmss.model.Show;
import com.bookmy.bmss.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;


@Repository

public interface UserRepository extends JpaRepository<User,Long> {

    List<Show> findByMovieId(String email);

    Boolean existingByEmail(String email);

//    List<Show> findByScreenId(Long screenId);

  //  List<Show> findByStartTimeBetween(LocalDateTime start,LocalDateTime end);

   // List<Show> findByMovie_IdAndScreen_Theater_City(Long movieId,String city);





   // Optional<Booking> findByBookingNumber(String bookingNumber);

    //List<Booking> findByShowId(Long id);

}
