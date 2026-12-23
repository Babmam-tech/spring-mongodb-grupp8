package se.iths.grupp8.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import se.iths.grupp8.model.Movie;

public interface MovieRepository extends MongoRepository<Movie, String> {
}