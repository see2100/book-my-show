package com.bookmy.bmss.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="show_seats")

//gatter -->run time pe ye data constructor generate kar dega
@Data
//geter seter ke baad constructor banate hai

//constructor
@NoArgsConstructor
@AllArgsConstructor

public class ShowSeat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;//tables

    @ManyToOne
    @JoinColumn(name = "show_id",nullable = false)
    private Show show;

    @ManyToOne
    @JoinColumn(name = "seat_id",nullable = false)
    private Seat seat;

    @Column(nullable = false)
    private String status;

    @Column(nullable = false)
    private Double price;



    @ManyToOne
    @JoinColumn(name = "booking_id")
    private Booking booking;

}
//1.32.19