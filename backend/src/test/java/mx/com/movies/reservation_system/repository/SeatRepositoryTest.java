package mx.com.movies.reservation_system.repository;

import mx.com.movies.reservation_system.TestcontainersConfiguration;
import mx.com.movies.reservation_system.model.Room;
import mx.com.movies.reservation_system.model.Seat;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.context.annotation.Import;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.List;

import static mx.com.movies.reservation_system.repository.TestDataFactory.createRoom;
import static mx.com.movies.reservation_system.repository.TestDataFactory.createSeat;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Import(TestcontainersConfiguration.class)
public class SeatRepositoryTest {

    @Autowired
    private RoomRepository roomRepository;
    @Autowired
    private SeatRepository seatRepository;
    @Autowired
    private TestEntityManager testEntityManager;

    @Test
    void saveAndReadSeat () {
        Room room = createRoom();
        roomRepository.save(room);

        Seat seat = createSeat(room);

        Seat saved = seatRepository.saveAndFlush(seat);
        testEntityManager.clear();

        assertNotNull(saved.getId());

        Seat testSeat = seatRepository.findById(saved.getId()).orElseThrow();

        assertEquals(saved.getId(), testSeat.getId());
        assertEquals("A", testSeat.getRowLabel());
        assertEquals(1, testSeat.getNumber());
    }

    @Test
    void saveDuplicatedSeat_fromSameRoom () {
        Room room = createRoom();
        roomRepository.save(room);

        Seat seat = createSeat(room);

        Seat saved = seatRepository.saveAndFlush(seat);
        testEntityManager.clear();

        assertNotNull(saved.getId());

        Seat duplicatedSeat = createSeat(room);
        assertThrows(
                DataIntegrityViolationException.class,
                () -> seatRepository.saveAndFlush(duplicatedSeat)
        );

    }

    @Test
    void saveRowLabelAndNumber_fromDifferentRoom () {
        Room room1 = createRoom("Sala 1");
        Room room2 = createRoom("Sala 2");
        roomRepository.saveAllAndFlush(List.of(room1,room2));

        Seat seat1 = createSeat(room1);
        Seat seat2 = createSeat(room2);

        List<Seat> savedSeats = seatRepository.saveAllAndFlush(List.of(seat1, seat2));
        testEntityManager.clear();

        assertEquals(2, savedSeats.size());
        assertNotNull(savedSeats.get(0).getId());
        assertNotNull(savedSeats.get(1).getId());

    }
}
