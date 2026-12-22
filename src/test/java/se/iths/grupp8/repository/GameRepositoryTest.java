package se.iths.grupp8.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.mongodb.test.autoconfigure.DataMongoTest;
import org.springframework.dao.DataIntegrityViolationException;
import se.iths.grupp8.model.Game;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataMongoTest
class GameRepositoryTest {

    @Autowired
    private GameRepository gameRepository;

    @BeforeEach
    void setUp() {
        gameRepository.deleteAll();
    }

    @Test
    void saveAndFindGame() {
        Game game = new Game("Minecraft", "Survival", 2011, 9.5, true);
        Game saved = gameRepository.save(game);
        Optional<Game> found = gameRepository.findById(saved.getId());
        assertTrue(found.isPresent());
        Game fromDb = found.get();
        assertEquals("Minecraft", fromDb.getTitle());
    }

    @Test
    void titleIsRequired() {
        Game game = new Game(null, "Survival", 2011, 9.5, true);
        assertThrows(DataIntegrityViolationException.class, () -> gameRepository.save(game));
    }
}
