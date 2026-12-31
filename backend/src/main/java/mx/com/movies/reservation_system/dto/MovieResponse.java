package mx.com.movies.reservation_system.dto;

import mx.com.movies.reservation_system.model.Movie;

import java.time.Instant;

public record MovieResponse(
        Long id,
        String title,
        String description,
        Integer durationMinutes,
        String genre,
        String posterUrl,
        Instant createdAt
) {
    public static MovieResponse from (Movie movie) {
        return new MovieResponse(
                movie.getId(),
                movie.getTitle(),
                movie.getDescription(),
                movie.getDurationMinutes(),
                movie.getGenre(),
                movie.getPosterUrl(),
                movie.getCreatedAt()
        );
    }
}
