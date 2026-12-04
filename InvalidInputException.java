// Custom exception: thrown when the user enters bad data
public class InvalidInputException extends Exception {
    public InvalidInputException(String message) {
        super(message);
    }
}
