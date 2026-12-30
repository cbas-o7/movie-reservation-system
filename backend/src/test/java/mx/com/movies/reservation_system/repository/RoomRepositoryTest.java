package mx.com.movies.reservation_system.repository;

import mx.com.movies.reservation_system.TestcontainersConfiguration;
import mx.com.movies.reservation_system.model.Room;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.context.annotation.Import;
import org.springframework.dao.DataIntegrityViolationException;

import static mx.com.movies.reservation_system.repository.TestDataFactory.createRoom;
import static mx.com.movies.reservation_system.repository.TestDataFactory.createSeat;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Import(TestcontainersConfiguration.class)
public class RoomRepositoryTest {

    @Autowired
    private RoomRepository roomRepository;
    @Autowired
    private SeatRepository seatRepository;
    @Autowired
    private TestEntityManager testEntityManager;

    @Test
    void saveAndReadRoom () {
        Room room = createRoom();

        Room saved = roomRepository.saveAndFlush(room);
        testEntityManager.clear();

        assertNotNull(saved.getId());

        Room testRoom = roomRepository.findById(saved.getId()).orElseThrow();

        assertEquals(saved.getId(), testRoom.getId());
        assertEquals("Sala 1", testRoom.getName());
        assertEquals(10,testRoom.getSeatRows());
        assertEquals(15,testRoom.getSeatsPerRow());
    }

    @Test
    void saveDuplicatedName () {
        Room room = createRoom();
        Room duplicatedRoom = createRoom();

        roomRepository.saveAndFlush(room);
        testEntityManager.clear();

        assertThrows(
                DataIntegrityViolationException.class,
                () -> roomRepository.saveAndFlush(duplicatedRoom)
        );
    }

    @Test
    void saveZeroSeatRows () {
        Room room = createRoom();
        room.setSeatRows(0);

        assertThrows(
                DataIntegrityViolationException.class,
                () -> roomRepository.saveAndFlush(room)
        );
    }

    @Test
    void saveZeroSeatsPerRows () {
        Room room = createRoom();
        room.setSeatsPerRow(0);

        assertThrows(
                DataIntegrityViolationException.class,
                () -> roomRepository.saveAndFlush(room)
        );
    }

    @Test
    void cascadeAndOrphanRemoval () {
        Room room = createRoom();
        room.getSeats().add( createSeat(room, "A", 1) );
        room.getSeats().add( createSeat(room, "A", 2) );

        Room saved = roomRepository.saveAndFlush(room);
        testEntityManager.clear();

        Room testRoom = roomRepository.findById(saved.getId()).orElseThrow();

        assertEquals(2, testRoom.getSeats().size());

        Long seatId = testRoom.getSeats().get(0).getId();
        testRoom.getSeats().remove(0);
        testEntityManager.flush();
        testEntityManager.clear();

        assertTrue(seatRepository.findById(seatId).isEmpty());
    }

}
