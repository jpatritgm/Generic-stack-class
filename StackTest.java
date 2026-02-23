import java.sql.SQLOutput;

/**
 * Test class to demonstrate the functionality of the generic Stack.
 */
public class StackTest {
    public static void main(String[] args) {

        // Integer Stack Test
        System.out.println("------ Integer Stack Test  ------");
        StackClass<Integer> numberStack = new StackClass<>(3);

        try {
            numberStack.push(10); // Autoboxing from int to Integer
            numberStack.push(20);
            numberStack.push(30);

            System.out.println("Stack contents: " + numberStack.list());
            System.out.println("Top element: " + numberStack.peek());
            System.out.println("Popped element: " + numberStack.pop());
            System.out.println("Contents after pop: " + numberStack.list());

            // Triggering an exception: pushing to a full stack
            System.out.println("Pushing 40, 50");
            numberStack.push(40);
            numberStack.push(50); // This should trigger the StackFullException

        } catch (StackFullException | StackEmptyException e) {
            System.out.println("EXCEPTION: " + e.getMessage());
        }

        System.out.println("\n------ String Stack Test ------");

        // String Stack Test
        StackClass<String> textStack = new StackClass<>();

        try {
            textStack.push("First");
            textStack.push("Second");
            textStack.push("Third");

            System.out.println("Stack contents: " + textStack.list());

            // Removing all elements to test empty exception
            textStack.pop();
            textStack.pop();
            textStack.pop();
            textStack.pop(); // This should trigger the StackEmptyException

        } catch (StackFullException | StackEmptyException e) {
            System.out.println("EXCEPTION: " + e.getMessage());
        }
    }
}