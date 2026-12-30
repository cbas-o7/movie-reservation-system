package mx.com.movies.reservation_system.repository;

import mx.com.movies.reservation_system.TestcontainersConfiguration;
import mx.com.movies.reservation_system.model.Movie;

import org.jspecify.annotations.NonNull;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.context.annotation.Import;
import org.springframework.dao.DataIntegrityViolationException;

import static mx.com.movies.reservation_system.repository.TestDataFactory.createMovie;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Import(TestcontainersConfiguration.class)
class MovieRepositoryTest {

    @Autowired
    private MovieRepository movieRepository;
    @Autowired
    private TestEntityManager testEntityManager;

    @Test
    void saveAndReadMovie () {
        Movie movie = createMovie();

        Movie saved = movieRepository.saveAndFlush(movie);
        testEntityManager.clear();

        assertNotNull(saved.getId());

        Movie testMovie = movieRepository.findById(movie.getId()).orElseThrow();

        assertEquals(saved.getId(), testMovie.getId());
        assertEquals("Avengers: Doomsday", testMovie.getTitle());
        assertEquals(movie.getDescription(), testMovie.getDescription());
        assertEquals(150, testMovie.getDurationMinutes());
        assertEquals("Accion", testMovie.getGenre());
        assertEquals(movie.getPosterUrl(), testMovie.getPosterUrl());
        assertNotNull(testMovie.getCreatedAt());


    }

    @Test
    void saveZeroMinutes () {
        Movie movie = createMovie();

        movie.setDurationMinutes(0);

        assertThrows(
                DataIntegrityViolationException.class,
                () -> movieRepository.saveAndFlush(movie)
        );
    }

}
