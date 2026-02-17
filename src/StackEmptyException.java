/**
 * Exception that is thrown when trying to access
 * an element from an empty stack.
 */
public class StackEmptyException extends Exception {

    public StackEmptyException(String message) {
        super(message);
    }
}