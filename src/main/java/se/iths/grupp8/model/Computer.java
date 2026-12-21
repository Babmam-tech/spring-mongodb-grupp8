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
        final StringBuilder sb = new StringBuilder("Computer{");
        sb.append("id='").append(id).append('\'');
        sb.append(", name='").append(name).append('\'');
        sb.append(", brand='").append(brand).append('\'');
        sb.append(", releaseDate=").append(releaseDate);
        sb.append(", refreshRate=").append(refreshRate);
        sb.append(", oled=").append(oled);
        sb.append('}');
        return sb.toString();
    }
}
