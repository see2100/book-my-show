package com.bookmy.bmss.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="movies")

//gatter -->run time pe ye data constructor generate kar dega
@Data
//geter seter ke baad constructor banate hai

//constructor
@NoArgsConstructor

@AllArgsConstructor

public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private String description;

    private String genre;

    private String durationMins;

    private String releaseDate;

    private String posterUrl;

    //mapping

    @OneToMany(mappedBy = "movie",cascade = CascadeType.ALL)
    private List<Show> shows;


}
