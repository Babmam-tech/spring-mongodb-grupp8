package se.iths.grupp8.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "games")
public class Game {

    @Id
    private String id;
    private String title;
    private String genre;
    private Integer releaseYear;
    private Double rating;
    private Boolean multiplayer;

    public Game() {
    }

    public Game(String title, String genre, Integer releaseYear, Double rating, Boolean multiplayer) {
        this.title = title;
        this.genre = genre;
        this.releaseYear = releaseYear;
        this.rating = rating;
        this.multiplayer = multiplayer;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public Integer getReleaseYear() {
        return releaseYear;
    }

    public Double getRating() {
        return rating;
    }

    public Boolean getMultiplayer() {
        return multiplayer;
    }

    @Override
    public String toString() {
        String mp;
        if (multiplayer == null) {
            mp = "Unknown";
        } else if (multiplayer) {
            mp = "Yes";
        } else {
            mp = "No";
        }
        return title + " (" + genre + ", " + releaseYear + ") Betyg: " + rating + ", Multiplayer: " + mp;
    }
}
