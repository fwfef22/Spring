package pl.zut.wi.weather.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import pl.zut.wi.weather.model.Location;

import java.util.List;
import java.util.Optional;

@RepositoryRestResource
public interface LocationRepository extends JpaRepository<Location, Long> {

    Page<Location> findByCountry(@Param("country") String country, Pageable pageable);

    List<Location> findByCity(@Param("city") String city);
}