package com.bookmy.bmss.controller;


import com.bookmy.bmss.dto.BookingDto;
import com.bookmy.bmss.dto.BookingRequestDto;
import com.bookmy.bmss.service.BookingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    BookingService bookingService;

    @PostMapping

public ResponseEntity<BookingDto> createBooking(@RequestBody BookingRequestDto bookingRequest) {

    return new ResponseEntity<>(booingService.createBooking(bookingRequest), HttpStatus.CREATED);

}
}
  //00.40.28