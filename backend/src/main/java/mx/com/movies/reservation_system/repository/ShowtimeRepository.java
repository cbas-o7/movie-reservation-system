package mx.com.movies.reservation_system.repository;

import mx.com.movies.reservation_system.model.Showtime;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShowtimeRepository extends JpaRepository<Showtime, Long> {
}
