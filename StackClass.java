import java.util.Arrays;

/**
 * A generic stack implementation using an array. This class provides methods to push, pop, peek,
 * and list the contents of the stack.
 * @param <T> the type of elements stored in the stack
 *  @author Patri-Julian
 * @version 2026-02-23
 */
public class StackClass <T> {
    private Object array[];
    private int count;        //  number of items in the stack

    /**
     * Default constructor that initializes the stack with a default size of 5.
     */
    public StackClass() {
        this(5);     // default stack size is 5
    }

    /**
     * Constructor that initializes the stack with a specified size.
     * @param size desired size of the stack
     */
    public StackClass(int size) {
        array = new Object[size];
        count = 0;     // stack size initially empty
    }

    /**
     * Pushes an item onto the top of the stack. If the stack is full, it throws a StackFullException.
     * @param item the item to be pushed onto the stack
     * @throws StackFullException if the stack is already full
     */
    public void push(T item) throws StackFullException {
        if (count == array.length) {
            throw new StackFullException();
        }
        array[count++] = item;
    }

    /**
     * Pops the top item from the stack and returns it. If the stack is empty, it throws a StackEmptyException.
     * @return the item popped from the top of the stack
     * @throws StackEmptyException if the stack is empty and there are no items to pop
     */
    public T pop() throws StackEmptyException {
        if (count == 0) {
            throw new StackEmptyException();
        }
        // top of the stack is the last item added, which is at index count - 1 - increment count first, then return the item -> prevent ArrayIndexOutOfBoundsException
        T item = (T) array[--count];
        array[count] = null; // remove reference to the popped item for garbage collection
        return item;
    }

    /**
     * Returns the top item of the stack without modifying the stack. If the stack is empty, it throws a StackEmptyException.
     * @return the item at the top of the stack
     * @throws StackEmptyException if the stack is empty and there are no items to peek at
     */
    public T peek() throws StackEmptyException {
        if (count == 0) {
            throw new StackEmptyException();
        }
        return (T) array[count - 1]; // return the top item without modifying the stack
    }

    /**
     * Returns a string representation of the stack contents, with items separated by semicolons.
     * The items are listed from the bottom of the stack to the top.
     * @return a string representation of the stack contents
     */
    public String list() {
        String result = "";
        for (int i = 0; i < count; i++) {
            result += array[i].toString();
            if (i < count - 1) {
                result += "; ";
            }
        }
        return result;
    }
}