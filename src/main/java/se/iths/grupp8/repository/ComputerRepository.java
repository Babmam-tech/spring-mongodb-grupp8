package se.iths.grupp8.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import se.iths.grupp8.model.Computer;

public interface ComputerRepository extends MongoRepository<Computer, String> {
}
