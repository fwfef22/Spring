package pl.zut.wi;

public class PersonNotFoundException extends RuntimeException {
    public PersonNotFoundException(int index) {
        super("Person not found at index: " + index);
    }
}