package mx.com.movies.reservation_system.repository;

import mx.com.movies.reservation_system.TestcontainersConfiguration;
import mx.com.movies.reservation_system.model.Movie;
import mx.com.movies.reservation_system.model.Room;
import mx.com.movies.reservation_system.model.Showtime;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.context.annotation.Import;
import org.springframework.dao.DataIntegrityViolationException;

import java.math.BigDecimal;
import java.time.Instant;

import static mx.com.movies.reservation_system.repository.TestDataFactory.createMovie;
import static mx.com.movies.reservation_system.repository.TestDataFactory.createRoom;
import static mx.com.movies.reservation_system.repository.TestDataFactory.createShowtime;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase ( replace = AutoConfigureTestDatabase.Replace.NONE)
@Import(TestcontainersConfiguration.class)
public class ShowtimeRepositoryTest {

    @Autowired
    private RoomRepository roomRepository;
    @Autowired
    private MovieRepository movieRepository;
    @Autowired
    private ShowtimeRepository showtimeRepository;
    @Autowired
    private TestEntityManager testEntityManager;

    @Test
    void saveAndReadShowtime () {
        Movie movie = movieRepository.saveAndFlush(createMovie());
        Room room = roomRepository.saveAndFlush(createRoom());

        Showtime showtime = createShowtime(movie, room);
        Showtime savedShowtime = showtimeRepository.saveAndFlush(showtime);
        testEntityManager.clear();

        Showtime testShowtime = showtimeRepository.findById(savedShowtime.getId()).orElseThrow();

        assertEquals(savedShowtime.getId(), testShowtime.getId());
        assertEquals(new BigDecimal("150.00"), testShowtime.getPrice());
        assertEquals(Instant.parse("2026-12-20T20:00:00Z"), testShowtime.getStartsAt());
    }

    @Test
    void saveShowWithZeroPrice () {
        Movie movie = movieRepository.saveAndFlush(createMovie());
        Room room = roomRepository.saveAndFlush(createRoom());

        Showtime showtime = createShowtime(movie, room);
        showtime.setPrice(new BigDecimal("0.00"));

        Showtime savedShowtime = showtimeRepository.saveAndFlush( showtime );
        testEntityManager.clear();

        Showtime testShowtime = showtimeRepository.findById( savedShowtime.getId()).orElseThrow();

        assertEquals(savedShowtime.getId(), testShowtime.getId());
        assertEquals(new BigDecimal("00.00"), testShowtime.getPrice());
        assertEquals(Instant.parse("2026-12-20T20:00:00Z"), testShowtime.getStartsAt());
    }

    @Test
    void saveShowWithNegativePrice () {
        Movie movie = movieRepository.saveAndFlush(createMovie());
        Room room = roomRepository.saveAndFlush(createRoom());

        Showtime showtime = createShowtime(movie, room);
        showtime.setPrice(new BigDecimal("-10.00"));

        assertThrows(
                DataIntegrityViolationException.class,
                () -> showtimeRepository.saveAndFlush(showtime)
        );
    }
}
