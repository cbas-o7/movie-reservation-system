package mx.com.movies.reservation_system.repository;

import mx.com.movies.reservation_system.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomRepository extends JpaRepository<Room, Long> {
}
