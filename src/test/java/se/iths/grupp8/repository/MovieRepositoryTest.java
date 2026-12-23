package se.iths.grupp8.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.mongodb.test.autoconfigure.DataMongoTest;
import org.springframework.dao.DataIntegrityViolationException;
import se.iths.grupp8.model.Movie;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataMongoTest
class MovieRepositoryTest {

    @Autowired
    private MovieRepository movieRepository;

    @BeforeEach
    void setUp() {
        movieRepository.deleteAll();
    }

    @Test
    void saveAndFindMovie() {
        Movie movie = new Movie("Up", 2009, true);
        Movie saved = movieRepository.save(movie);
        Optional<Movie> found = movieRepository.findById(saved.getId());
        assertTrue(found.isPresent());
        Movie fromDb = found.get();
        assertEquals("Up", fromDb.getTitle());
        assertEquals(2009, fromDb.getYear());
        assertEquals(true, fromDb.getWatched());
    }

    @Test
    void titleIsRequired() {
        Movie movie = new Movie(null, 2009, true);
        assertThrows(DataIntegrityViolationException.class, () -> movieRepository.save(movie));
    }
}