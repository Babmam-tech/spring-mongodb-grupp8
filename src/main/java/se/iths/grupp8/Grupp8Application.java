package se.iths.grupp8;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import se.iths.grupp8.model.Game;
import se.iths.grupp8.repository.GameRepository;

import java.util.List;

@SpringBootApplication
public class Grupp8Application implements CommandLineRunner {

    private final GameRepository gameRepository;

    @Value("${app.run.enabled:true}")
    private boolean runEnabled;

    public Grupp8Application(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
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
    }
}