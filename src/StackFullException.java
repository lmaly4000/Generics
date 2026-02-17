/**
 * Exception that is thrown when trying to push
 * an element into a full stack.
 */
public class StackFullException extends Exception {

    public StackFullException(String message) {
        super(message);
    }
}