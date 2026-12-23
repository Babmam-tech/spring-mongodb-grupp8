package se.iths.grupp8.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "movies")
public class Movie {

    @Id
    private String id;

    private String title;
    private Integer year;
    private Boolean watched;

    public Movie(String title, Integer year, Boolean watched) {
        this.title = title;
        this.year = year;
        this.watched = watched;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Integer getYear() {
        return year;
    }

    public Boolean getWatched() {
        return watched;
    }

    @Override
    public String toString() {
        return "Movie{id='" + id + "', title='" + title + "', year=" + year + ", watched=" + watched + "}";
    }
}