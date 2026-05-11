package com.bookmy.bmss.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name="payments")

//gatter -->run time pe ye data constructor generate kar dega
@Data
//geter seter ke baad constructor banate hai

//constructor
@NoArgsConstructor
@AllArgsConstructor

public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String transactionId;

//group question -- methods bhi toh aayeg apayments ka

    @Column(nullable = false)
    private Double amount;

    @Column(nullable = false)
    private LocalDateTime paymentTime;

    @Column(nullable = false)
    private String paymentMethod;

    @Column(nullable = false)
    private String status; //succes failed panding


    @OneToOne(mappedBy = "payment")
    private Booking booking;

}
