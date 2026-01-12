/**
 * This class implements the StackADT interface using a singly linked list 
 * as the underlying data structure.
 * 
 * Example usage:
 * StackADT stack = new LinkedListBasedStack();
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
public class LinkedListBasedStack implements StackADT {
    private Node head;
    private int size;

    /**
     * This constructor initializes the stack with no nodes by setting the
     * head reference to null and the size to 0.
     */
    public LinkedListBasedStack() {
        this.head = null;
        this.size = 0;
    } 

    /**
     * Pushes an {@code item} onto the top of the stack.
     *
     * @param item the String item to be pushed onto the stack
     */
    @Override
    public void push(String item) {
        Node newNode = new Node(item);
        newNode.setNext(head);
        head = newNode;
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
        String popped = head.getData();
        head = head.getNext();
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
        return head.getData();
    }

    /**
     * Checks whether the stack is empty.
     *
     * @return {@code true} if the stack is empty; {@code false} otherwise
     */
    @Override
    public boolean isEmpty() {
        if(head == null){
            return true;
        }
        return false;
    }
    
}
