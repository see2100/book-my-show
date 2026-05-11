package com.bookmy.bmss.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name="Bookings")

//gatter -->run time pe ye data constructor generate kar dega
@Data
//geter seter ke baad constructor banate hai

//constructor
@NoArgsConstructor
@AllArgsConstructor

public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;



    //booking number
//set value for number
    //its called validation
    @Column(nullable = false,unique = true)

    private String bookingNumber;

     @Column(nullable = false)
    private LocalDateTime bookingTime;

     @ManyToOne
     @Column(name = "show_id",nullable = false)
     private User user;


     @Column(nullable = false)
     private String status;

     @Column(nullable = false)
     private Double totalAmount;


     //is booking se kise aur ka rishta hai
    //seat ki booking kar rahe hai na ki move ki
    //showseats


    @OneToMany(mappedBy = "booking",cascade = CascadeType.ALL)
    private List<ShowSeat> showSeats;


    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "payment_id")

    private Payment payment;






    //
}
