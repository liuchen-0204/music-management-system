package com.music.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "music")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Music {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String artist;

    private String album;

    @Column(name = "release_year")
    private Integer releaseYear;

    private String genre;

    @Column(name = "duration_seconds")
    private Integer durationSeconds;

    private Integer rating; // 1-5

    @Column(columnDefinition = "TEXT")
    private String notes;

    @Column(name = "added_date")
    private LocalDate addedDate;

    @PrePersist
    protected void onCreate() {
        addedDate = LocalDate.now();
    }
}