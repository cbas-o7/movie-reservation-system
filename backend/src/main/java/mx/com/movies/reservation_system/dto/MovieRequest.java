package mx.com.movies.reservation_system.dto;

public record MovieRequest (
        String title,
        String description,
        Integer durationMinutes,
        String genre,
        String posterUrl
) {
}
