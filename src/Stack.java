/**
 * Generic stack implementation (LIFO principle).
 * The last inserted element is the first removed.
 *
 * @param <T> data type of the stack elements
 */
public class Stack<T> {

    private Object[] elements; // object array (generic arrays not allowed)
    private int top;           // index of next free position

    /**
     * Default constructor.
     * Creates a stack with capacity 10.
     */
    public Stack() {
        this.elements = new Object[10];
        this.top = 0;
    }

    /**
     * Constructor with parameters.
     *
     * @param capacity maximum size of the stack
     */
    public Stack(int capacity) {
        this.elements = new Object[capacity];
        this.top = 0;
    }

    /**
     * Pushes a new element onto the stack.
     *
     * @param value element to insert
     * @throws StackFullException if stack is full
     */
    public void push(T value) throws StackFullException {
        if (top >= elements.length) {
            throw new StackFullException("Stack is full.");
        }
        elements[top++] = value;
    }

    /**
     * Removes and returns the top element.
     *
     * @return removed element
     * @throws StackEmptyException if stack is empty
     */
    public T pop() throws StackEmptyException {
        if (top == 0) {
            throw new StackEmptyException("Stack is empty.");
        }

        T value = (T) elements[--top]; // cast required
        elements[top] = null;          // avoid memory leak
        return value;
    }

    /**
     * Returns the top element without removing it.
     *
     * @return top element
     * @throws StackEmptyException if stack is empty
     */
    public T peek() throws StackEmptyException {
        if (top == 0) {
            throw new StackEmptyException("Stack is empty.");
        }

        return (T) elements[top - 1];
    }

    /**
     * Lists all stack elements separated by ';'.
     *
     * @return concatenated string of elements
     */
    public String list() {
        String result = "";

        for (int i = 0; i < top; i++) {
            result += elements[i];
            if (i < top - 1) {
                result += ";";
            }
        }

        return result;
    }
}
