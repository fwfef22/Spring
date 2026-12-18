package pl.zut.wi.weather.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import pl.zut.wi.weather.model.Location;
import pl.zut.wi.weather.model.WeatherData;
import pl.zut.wi.weather.repository.LocationRepository;
import pl.zut.wi.weather.repository.WeatherDataRepository;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api")
public class WeatherIntegrationController {

    private static final Logger log = LoggerFactory.getLogger(WeatherIntegrationController.class);

    private final LocationRepository locationRepository;
    private final WeatherDataRepository weatherDataRepository;

    public WeatherIntegrationController(LocationRepository locationRepository,
                                          WeatherDataRepository weatherDataRepository) {
        this.locationRepository = locationRepository;
        this.weatherDataRepository = weatherDataRepository;
    }

    @GetMapping("/locations")
    public List<Location> getLocations() {
        log.debug("Fetching all locations");
        return locationRepository.findAll();
    }

    @PostMapping("/locations")
    public ResponseEntity<Location> createLocation(@RequestBody Location location) {
        if (location == null || isBlank(location.getCity()) || isBlank(location.getCountry())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Pola 'city' oraz 'country' są wymagane");
        }
        Location saved = locationRepository.save(location);
        log.info("Created location id={} city={}", saved.getId(), saved.getCity());
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("/locations/{id}/weather")
    public List<WeatherData> getWeatherForLocation(@PathVariable Long id,
                                                    @RequestParam(required = false) LocalDate fromDate) {
        Location location = locationRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Nie znaleziono lokalizacji o id=" + id));
        LocalDate effectiveDate = fromDate != null ? fromDate : LocalDate.of(1970, 1, 1);
        return weatherDataRepository
                .findByDateGreaterThanEqualAndLocation(effectiveDate, location, Pageable.unpaged())
                .getContent();
    }

    @PostMapping("/locations/{id}/weather")
    public ResponseEntity<WeatherData> addWeatherData(@PathVariable Long id,
                                                      @RequestBody WeatherData request) {
        Location location = locationRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Nie znaleziono lokalizacji o id=" + id));
        if (request == null || request.getTemperature() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Pole 'temperature' jest wymagane");
        }
        request.setLocation(location);
        if (request.getDate() == null) {
            request.setDate(LocalDate.now());
        }
        WeatherData saved = weatherDataRepository.save(request);
        log.info("Added weather data id={} for locationId={}", saved.getId(), id);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}