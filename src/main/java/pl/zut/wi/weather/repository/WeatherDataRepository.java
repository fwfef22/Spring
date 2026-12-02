package pl.zut.wi.weather.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.format.annotation.DateTimeFormat;
import pl.zut.wi.weather.model.Location;
import pl.zut.wi.weather.model.WeatherData;

import java.time.LocalDate;

@RepositoryRestResource
public interface WeatherDataRepository extends JpaRepository<WeatherData, Long> {

    Page<WeatherData> findByDateGreaterThanEqualAndLocation(
            @Param("date") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate date,
            @Param("location") Location location,
            Pageable pageable
    );
}