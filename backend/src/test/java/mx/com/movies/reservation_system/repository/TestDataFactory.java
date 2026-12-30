package mx.com.movies.reservation_system.repository;

import mx.com.movies.reservation_system.model.Movie;
import mx.com.movies.reservation_system.model.Room;
import mx.com.movies.reservation_system.model.Seat;
import mx.com.movies.reservation_system.model.Showtime;

import java.math.BigDecimal;
import java.time.Instant;

public final class TestDataFactory {

    private TestDataFactory () {}

    public static Movie createMovie () {
        Movie movie = new Movie();
        movie.setTitle("Avengers: Doomsday");
        movie.setDescription("Es la película número 39 del Universo cinematográfico de Marvel (UCM) y la quinta entrega principal de la saga Avengers (después de Avengers: Endgame), dirigida por Anthony y Joe Russo. En medio del colapso del multiverso, héroes de distintas realidades —los Vengadores, los Nuevos Vengadores y los wakandianos (Tierra-616), los Cuatro Fantásticos (Tierra-828) y los X-Men (Tierra-10005)— entran en colisión y tienen que unirse para frenar a Victor von Doom / Doctor Doom, interpretado por Robert Downey Jr.");
        movie.setDurationMinutes(150);
        movie.setGenre("Accion");
        movie.setPosterUrl("https://m.media-amazon.com/images/M/MV5BZmE1ODE1ZTUtNzc4OS00NmFhLTlkMTYtOGE5OThhNTczOGIyXkEyXkFqcGc@._V1_.jpg");

        return movie;
    }

    /**
     * Crea un objeto Room con parametros por default para tests.
     */
    public static Room createRoom () {
        return createRoom("Sala 1");
    }

    /**
     * Crea un objeto Room parametrizado.
     *
     * @param name nombre de la sala.
     */
    public static Room createRoom (String name) {
        Room room = new Room();
        room.setName(name);
        room.setSeatRows(10);
        room.setSeatsPerRow(15);

        return room;
    }

    /**
     * Crea un objeto Seat con parametros por default para tests.
     *
     * @param room objeto Room a la que pertenece la sala.
     */
    public static Seat createSeat(Room room) {
        return createSeat(room, "A", 1);
    }

    /**
     * Crea un objeto Room y Seat parametrizados.
     *
     * @param room objeto room a la que pertenece la sala.
     * @param rowLabel fila del asiento.
     * @param number numero del asiento.
     */
    public static Seat createSeat(Room room, String rowLabel, Integer number) {
        Seat seat = new Seat();
        seat.setRoom(room);
        seat.setRowLabel(rowLabel);
        seat.setNumber(number);

        return seat;
    }

    /**
     * Crea un objeto Seat con parametros por default para tests.
     *
     *
     * @param movie objeto Movie a la que pertenece la sala.
     * @param room objeto Room a la que pertenece la sala.
     */
    public static Showtime createShowtime(Movie movie, Room room) {
        return createShowtime(movie, room, new BigDecimal("150.00"), Instant.parse("2026-12-20T20:00:00Z"));
    }

    /**
     * Crea un objeto Showtime, Room y Seat parametrizados.
     *
     * @param movie pelicula de la funcion.
     * @param room objeto room de la sala.
     * @param price precio de la funcion.
     */
    public static Showtime createShowtime(Movie movie, Room room, BigDecimal price, Instant startAt) {
        Showtime showtime = new Showtime();
        showtime.setMovie(movie);
        showtime.setRoom(room);
        showtime.setPrice(price);
        showtime.setStartsAt(startAt);

        return showtime;
    }
}
