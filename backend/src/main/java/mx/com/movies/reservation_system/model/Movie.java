package mx.com.movies.reservation_system.model;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "movies")
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private String description;

    @Column(nullable = false)
    private Integer durationMinutes;

    private String genre;

    private String posterUrl;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;


    @PrePersist
    protected void onCreated () {
        this.createdAt = Instant.now();
    }

    public Movie () {}

    /////////////////////////////////////
    /// GETTER's AND SETTER's
    /////////////////////////////////////

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(Integer durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getPosterUrl() {
        return posterUrl;
    }

    public void setPosterUrl(String posterUrl) {
        this.posterUrl = posterUrl;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
