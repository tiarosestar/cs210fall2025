/**
 * This class implements the StackADT interface using an array as 
 * the underlying data structure.
 * 
 * Example usage:
 * StackADT stack = new ArrayBasedStack();
 * stack.push("A");
 * stack.push("B");
 * stack.push("C");
 * stack.pop(); // returns C
 * stack.peek(); // returns B
 * 
 * @author Tianna Balkam
 * @version 1.1
 * @since fall 2025
 */
public class ArrayBasedStack implements StackADT {
    private String[] array;
    private int capacity;
    private int size;

    /**
     * This constructor initializes the internal array used to store stack
     * elements and sets the current size of the stack to 0.
     */
    public ArrayBasedStack(){
        this.capacity = 1;
        array = new String[capacity];
        this.size = 0;
    }

    /**
     * Pushes an {@code item} onto the top of the stack.
     *
     * @param item the String item to be pushed onto the stack
     */
    @Override
    public void push(String item) {
        if(size == capacity){
            capacity = capacity * 2;
            String[] newArray = new String[capacity];
            for(int i = 0; i < size; i++){
                newArray[i] = array[i];
            }
            array = newArray;
        }
        array[size] = item;
        size++;
    }

    /**
     * Removes and returns the item at the top of the stack.
     *
     * @return the String item removed from the top of the stack
     * @throws java.util.EmptyStackException if the stack is empty
     */
    @Override
    public String pop() {
        if(isEmpty()){
            throw new java.util.EmptyStackException();
        }
        String popped = array[size-1];
        size--;
        return popped;
    }

    /**
     * Returns the item at the top of the stack without removing it.
     *
     * @return the String item at the top of the stack
     * @throws java.util.EmptyStackException if the stack is empty
     */
    @Override
    public String peek() {
        if(isEmpty()){
            throw new java.util.EmptyStackException();
        }
        return array[size-1];
    }

    /**
     * Checks whether the stack is empty.
     *
     * @return {@code true} if the stack is empty; {@code false} otherwise
     */
    @Override
    public boolean isEmpty() {
        if(size == 0){
            return true;
        }
        return false;
    }
    
}
