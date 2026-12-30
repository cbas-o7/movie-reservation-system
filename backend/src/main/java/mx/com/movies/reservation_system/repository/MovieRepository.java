package mx.com.movies.reservation_system.repository;

import mx.com.movies.reservation_system.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Long> {
}
