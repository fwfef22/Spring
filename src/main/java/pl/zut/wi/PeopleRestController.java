package pl.zut.wi;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/people")
public class PeopleRestController {

    private final PeopleService peopleService;

    public PeopleRestController(PeopleService peopleService) {
        this.peopleService = peopleService;
    }

    private void validateIndex(int index) {
        if (index < 0 || index >= peopleService.getPeople().size()) {
            throw new PersonNotFoundException(index);
        }
    }

    @GetMapping
    public ResponseEntity<List<Person>> getPeople() {
        return ResponseEntity.ok(peopleService.getPeople());
    }

    @GetMapping("/{index}")
    public ResponseEntity<Person> getPerson(@PathVariable int index) {
        validateIndex(index);
        return ResponseEntity.ok(peopleService.getPerson(index));
    }

    @PostMapping
    public ResponseEntity<Person> addPerson(@RequestBody Person person) {
        peopleService.addPerson(person);
        return ResponseEntity.status(HttpStatus.CREATED).body(person);
    }

    @PutMapping("/{index}")
    public ResponseEntity<Person> updatePerson(@PathVariable int index, @RequestBody Person person) {
        validateIndex(index);
        peopleService.updatePerson(index, person);
        return ResponseEntity.ok(peopleService.getPerson(index));
    }

    @DeleteMapping("/{index}")
    public ResponseEntity<Void> removePerson(@PathVariable int index) {
        validateIndex(index);
        peopleService.removePerson(index);
        return ResponseEntity.noContent().build();
    }

    @ExceptionHandler(PersonNotFoundException.class)
    public ResponseEntity<Void> handlePersonNotFound(PersonNotFoundException ex) {
        return ResponseEntity.notFound().build();
    }
}