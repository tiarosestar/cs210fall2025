/**
 * This class represents a node in a singly linked list.
 * Each node stores a string value and a reference to the next node.
 * 
 * Example usage:
 * Node newNode = new Node("A");
 * newNode.setNext("B");
 * newNode.getData(); // returns A
 * newNode.getNext(); // returns B
 * 
 * @author Tianna Balkam
 * @version 1.1
 * @since fall 2025
 */
public class Node {
    private String data;
    private Node next;

    /**
     * Constructs a new node with the specified {@code data}.
     *
     * @param data the data value to store in this node
     */
    public Node(String data) {
        this.data = data;
        this.next = null;
    }

    /**
     * Constructs a new node with the specified {@code data} and {@code next} reference.
     *
     * @param data the data value to store in this node
     * @param next the next node in the linked list
     */
    public Node(String data, Node next) {
        this.data = data;
        this.next = next;
    }

    /**
     * Returns the {@code data} stored in this node.
     *
     * @return the string data contained in this node
     */
    public String getData() {
        return data;
    }
    
    /**
     * Sets the {@code data} stored in this node.
     *
     * @param data the new data value to assign to this node
     */
    public void setData(String data) {
        this.data = data;
    }

    /**
     * Returns the {@code next} node referenced by this node.
     *
     * @return the next node
     */
    public Node getNext() {
        return next;
    }

    /**
     * Sets the {@code next} node reference for this node.
     *
     * @param next the node to be set as the next node
     */
    public void setNext(Node next) {
        this.next = next;
    }

}