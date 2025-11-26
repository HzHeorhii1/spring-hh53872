package com.example.weather.repository;

import com.example.weather.model.Location;
import com.example.weather.model.WeatherData;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@RepositoryRestResource(collectionResourceRel = "weather", path = "weather")
public interface WeatherDataRepository extends JpaRepository<WeatherData, Long> {

    @RestResource(path = "since", rel = "since")
    Page<WeatherData> findByObservationDateGreaterThanEqualAndLocation(
            @Param("date") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            @Param("location") Location location,
            Pageable pageable
    );

    @RestResource(path = "byCity", rel = "byCity")
    Page<WeatherData> findByLocationCityIgnoreCase(@Param("city") String city, Pageable pageable);
}

