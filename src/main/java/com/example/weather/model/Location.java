package com.example.weather.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "locations")
public class Location {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "city", nullable = false, length = 64)
    private String city;

    @Column(name = "country_code", nullable = false, length = 64)
    private String countryCode;

    @Column(name = "display_name", length = 128)
    private String displayName;

    @Column(name = "time_zone", length = 64)
    private String timeZone;

    @OneToMany(mappedBy = "location", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @JsonIgnoreProperties("location")
    private List<WeatherData> weatherReadings = new ArrayList<>();

    public Location() {
    }

    public Location(String city, String countryCode, String displayName, String timeZone) {
        this.city = city;
        this.countryCode = countryCode;
        this.displayName = displayName;
        this.timeZone = timeZone;
    }

    public Long getId() {
        return id;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public String getTimeZone() {
        return timeZone;
    }

    public void setTimeZone(String timeZone) {
        this.timeZone = timeZone;
    }

    public List<WeatherData> getWeatherReadings() {
        return weatherReadings;
    }

    public void addWeatherReading(WeatherData reading) {
        weatherReadings.add(reading);
        reading.setLocation(this);
    }

    public void removeWeatherReading(WeatherData reading) {
        weatherReadings.remove(reading);
        reading.setLocation(null);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Location location)) {
            return false;
        }
        return id != null && id.equals(location.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Location{" +
                "id=" + id +
                ", city='" + city + '\'' +
                ", countryCode='" + countryCode + '\'' +
                '}';
    }
}

