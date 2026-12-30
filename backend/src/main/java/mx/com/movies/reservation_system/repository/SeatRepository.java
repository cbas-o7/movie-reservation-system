package mx.com.movies.reservation_system.repository;

import mx.com.movies.reservation_system.model.Seat;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SeatRepository extends JpaRepository<Seat, Long> {
}
