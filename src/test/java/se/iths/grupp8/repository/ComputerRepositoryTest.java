package se.iths.grupp8.repository;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.mongodb.test.autoconfigure.DataMongoTest;
import org.springframework.dao.DataIntegrityViolationException;
import se.iths.grupp8.model.Computer;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;


@DataMongoTest
class ComputerRepositoryTest {

    @Autowired
    private ComputerRepository repository;

    @BeforeEach
    void emptyCollection() {
        repository.deleteAll();
    }

    @Test
    void saveAndGetComputer() {
        Computer computer = new Computer("ROG STRIX", "Asus", LocalDate.of(2024, 5, 1), 240, true);

        Computer savedComputer = repository.save(computer);
        Optional<Computer> resultComputer = repository.findById(savedComputer.getId());

        assertTrue(resultComputer.isPresent());
        Computer foundComputer = resultComputer.get();
        assertEquals("ROG STRIX", foundComputer.getName());
    }
    @Test
    void testValidationRule() {
        Computer computer = new Computer(null, "ASUS", null, null, null);

        assertThrows(DataIntegrityViolationException.class,
                () -> repository.save(computer));
    }
}
