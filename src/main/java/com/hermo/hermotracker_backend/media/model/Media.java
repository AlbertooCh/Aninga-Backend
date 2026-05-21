package com.hermo.hermotracker_backend.media.model;

import jakarta.persistence.*;
import lombok.*;
import org.w3c.dom.Text;

import java.time.LocalDate;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "media")
public class Media {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "mal_id", nullable = false)
    private int malID;

    @Enumerated(EnumType.STRING)
    @Column(name = "media_type", nullable = false, length = 20)
    private MediaType mediaType;

    @Column(nullable = false, length = 255)
    private String title;

    @Column(name = "title_english", length = 255)
    private String titleEnglish;

    @Column(name = "image_url", length = 500)
    private String imageUrl;

    @Column
    private int chapters;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private MediaStatus status;

    @Column(name = "average_score")
    private float averageScore;

    @Column(columnDefinition = "TEXT")
    private String synopsis;

    @Column
    private int year;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private Season season;

    @Column(name = "created_at")
    private LocalDate createdAt;

    @Column(name = "updated_at")
    private LocalDate updatedAt;

    @ManyToMany
    @JoinTable(
            name = "media_genres",
            joinColumns = @JoinColumn(name = "media_id"),
            inverseJoinColumns = @JoinColumn(name = "genre_id")
    )
    private List<Genre> genres;
}