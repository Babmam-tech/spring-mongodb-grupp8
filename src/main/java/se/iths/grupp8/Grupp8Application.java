package se.iths.grupp8;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import se.iths.grupp8.model.Computer;
import se.iths.grupp8.model.Game;
import se.iths.grupp8.model.Movie;
import se.iths.grupp8.repository.ComputerRepository;
import se.iths.grupp8.repository.GameRepository;
import se.iths.grupp8.repository.MovieRepository;

import java.time.LocalDate;
import java.util.List;

@SpringBootApplication
public class Grupp8Application implements CommandLineRunner {

    private final GameRepository gameRepository;
    private final ComputerRepository computerRepository;
    private final MovieRepository movieRepository;

    @Value("${app.run.enabled:true}")
    private boolean runEnabled;

    public Grupp8Application(GameRepository gameRepository, ComputerRepository computerRepository, MovieRepository movieRepository) {
        this.gameRepository = gameRepository;
        this.computerRepository = computerRepository;
        this.movieRepository = movieRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(Grupp8Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        if (!runEnabled) {
            return;
        }
        Game game = new Game("Counter-Strike 2", "FPS", 2023, 9.6, true);
        gameRepository.save(game);
        List<Game> games = gameRepository.findAll();
        for (Game g : games) {
            IO.println(g);
        }
        Computer computer = new Computer("MacBook Pro 14 M4", "Apple", LocalDate.of(2024, 11, 8), 120, false);
        computerRepository.save(computer);
        List<Computer> computerList = computerRepository.findAll();
        for (Computer c : computerList) {
            IO.println(c);
        }
        Movie movie = new Movie("Home Alone", 1990, true);
        movieRepository.save(movie);
        List<Movie> movies = movieRepository.findAll();
        for (Movie m : movies) {
            IO.println(m);
        }
    }
}