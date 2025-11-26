package com.example.weather.repository;

import com.example.weather.model.Location;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;

import java.util.Optional;

@RepositoryRestResource(collectionResourceRel = "locations", path = "locations")
public interface LocationRepository extends JpaRepository<Location, Long> {

    @RestResource(path = "byCountry", rel = "byCountry")
    Page<Location> findByCountryCodeIgnoreCase(@Param("country") String countryCode, Pageable pageable);

    @RestResource(path = "byCity", rel = "byCity")
    Optional<Location> findByCityIgnoreCase(@Param("city") String city);
}

