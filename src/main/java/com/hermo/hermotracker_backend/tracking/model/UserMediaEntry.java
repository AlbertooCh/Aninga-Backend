package com.hermo.hermotracker_backend.tracking.model;

import com.hermo.hermotracker_backend.media.model.Media;
import com.hermo.hermotracker_backend.user.model.User;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(
        name = "user_media_entries",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"user_id", "media_id"})
        }
)
public class UserMediaEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /*
     * Usuario propietario de esta entrada.
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    /*
     * Anime/manga asociado a esta entrada.
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "media_id", nullable = false)
    private Media media;

    /*
     * Estado personal del usuario:
     * PLANNED, IN_PROGRESS, COMPLETED, ON_HOLD, DROPPED...
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "tracking_status", nullable = false, length = 30)
    private TrackingStatus trackingStatus;

    /*
     * Episodios/capítulos consumidos por el usuario.
     */
    @Column(nullable = false)
    private int progress ;

    /*
     * Nota personal del usuario.
     * Puedes permitir 0-10 o null si aún no ha puntuado.
     */
    @Column(name = "user_score")
    private Float userScore;

    @Builder.Default
    @Column(nullable = false)
    private boolean favorite = false;

    @Column(columnDefinition = "TEXT")
    private String notes;

    @Column(name = "started_at")
    private LocalDate startedAt;

    @Column(name = "completed_at")
    private LocalDate completedAt;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDate createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDate updatedAt;
}