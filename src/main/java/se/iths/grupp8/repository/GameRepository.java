package se.iths.grupp8.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import se.iths.grupp8.model.Game;

public interface GameRepository extends MongoRepository<Game, String> {
}
