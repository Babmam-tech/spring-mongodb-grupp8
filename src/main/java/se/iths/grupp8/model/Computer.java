package se.iths.grupp8.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Document(collection = "computers")
public class Computer {

    @Id
    private String id;

    private String name;
    private String brand;
    private LocalDate releaseDate;
    private Integer refreshRate;
    private Boolean oled;

    public Computer(String name, String brand, LocalDate releaseDate, Integer refreshRate, Boolean oled) {
        this.name = name;
        this.brand = brand;
        this.releaseDate = releaseDate;
        this.refreshRate = refreshRate;
        this.oled = oled;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getBrand() {
        return brand;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public Integer getRefreshRate() {
        return refreshRate;
    }

    public Boolean getOled() {
        return oled;
    }

    @Override
    public String toString() {
        String date = releaseDate != null ? releaseDate.toString() : "Unknown Date";
        String hz = refreshRate != null ? refreshRate + " Hz" : "Unknown Hz";
        String screen;
        if (oled == null) {
            screen = "Unknown";
        } else if (oled) {
            screen = "Yes";
        } else {
            screen = "No";
        }
        return "Id: %s | %s (%s, %s) %s, OLED: %s".formatted(id, name, brand, date, hz, screen);
    }
}
