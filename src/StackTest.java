/**
 * Test class for the generic Stack.
 * Demonstrates functionality with numbers and text.
 */
public class StackTest {

    public static void main(String[] args) {

        try {
            // ---------- NUMBER STACK TEST ----------
            // Create stack with capacity 3
            Stack<Integer> numberStack = new Stack<>(3);

            // Push elements
            numberStack.push(10);
            numberStack.push(20);
            numberStack.push(30);

            // Show list content
            System.out.println("Number stack: " + numberStack.list());

            // Peek top element
            System.out.println("Peek: " + numberStack.peek());

            // Pop element
            System.out.println("Pop: " + numberStack.pop());
            System.out.println("After pop: " + numberStack.list());

            // Trigger StackFullException
            numberStack.push(40); // stack full now
            // numberStack.push(50); // uncomment to test exception


            // ---------- TEXT STACK TEST ----------
            Stack<String> textStack = new Stack<>(2);

            textStack.push("Hello");
            textStack.push("World");

            System.out.println("\nText stack: " + textStack.list());
            System.out.println("Peek: " + textStack.peek());

            System.out.println("Pop: " + textStack.pop());
            System.out.println("Pop: " + textStack.pop());

            // Trigger StackEmptyException
            // textStack.pop(); // uncomment to test exception

        } catch (StackFullException | StackEmptyException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
