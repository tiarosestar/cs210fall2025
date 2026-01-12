public class LinkedBasedList implements ListADT {
    private Node head;
    private int size;

    public LinkedBasedList() {
        this.head = null;
        this.size = 0;
    }
    // Inserts the specified string at the specified index
    @Override
    public boolean add(int index, String s) {
        if(index < 0 || index > size){
            return false;
        }
        Node newNode = new Node(s);
        if(index == 0){
            // inserts node at the beginning of the list
            newNode.setNext(head);
            head = newNode;
            size++;
            return true;
        }
        Node current = head;
        int currIndex = 0;
        // traverses through the list until the node before index is reached
        while(currIndex < index-1){
            current = current.getNext();
            currIndex++;
        }
        // makes the new node point to the node currently at index
        newNode.setNext(current.getNext());
        // makes the node before index point to the new node
        current.setNext(newNode);
        size++;
        return true;
    }

    // Removes and returns the string at the specified index
    @Override
    public String remove(int index) {
        if(index < 0 || index >= size){
            return "";
        }
        if (index == 0) {
            // removes node from the beginning of the list
            String removedNode = head.getData();
            head = head.getNext();
            size--;
            return removedNode;
        }
        Node current = head;
        int currIndex = 0;
        // traverses through the list until the node before index is reached
        while(currIndex < index-1){
            current = current.getNext();
            currIndex++;
        }
        String removedNode = current.getNext().getData();
        // makes the node before index point to the node after the node at index
        current.setNext(current.getNext().getNext());
        size--;
        return removedNode;
    }

    // Removes all elements from the list
    @Override
    public void clear() {
        head = null;
        size = 0;
    }

    // Returns a string representation of the list with elements separated by the given separator
    @Override
    public String print(String sep) {
        String sepArray = "";
        Node current = head;
        while (current != null) {
            sepArray += current.getData();
            // appends the separator if current node is not the last node
            if(current.getNext() != null){
                sepArray += sep;
            }
            current = current.getNext();
        }
        return sepArray;
    }

    // Retrieves the string at the specified index
    @Override
    public String getIndex(int index) {
        if(index < 0 || index >= size){
            throw new IndexOutOfBoundsException("Invalid index: -1");
        }
        Node current = head;
        int currIndex = 0;
        // traverses through the list until the node at index is reached
        while(currIndex < index){
            current = current.getNext();
            currIndex++;
        }
        return current.getData();
    }

    // Returns the number of elements currently stored in the list
    @Override
    public int size() {
        return size;
    }

    // Determines whether the specified string exists in the list
    @Override
    public boolean contains(String s) {
        Node current = head;
        while(current != null){
            if(current.getData().equals(s)){
                return true;
            }
            current = current.getNext();
        }
        return false;
    }

    // Returns the index of the first occurrence of the specified string in the list
    @Override
    public int indexOf(String s) {
        Node current = head;
        int currIndex = 0;
        while(current != null){
            if(current.getData().equals(s)){
                return currIndex;
            }
            current = current.getNext();
            currIndex++;
        }
        return -1;
    }

    // Replaces the element at the specified position in this list with the given string
    @Override
    public boolean set(int index, String s) {
        if(index < 0 || index >= size){
            return false;
        }
        Node current = head;
        int currIndex = 0;
        // current moves to next node until node at index is reached
        while(currIndex < index){
            current = current.getNext();
            currIndex++;
        }
        current.setData(s);
        return true;
    }

    // Reverses the order of all elements in the list
    @Override
    public void reverse(){
        Node prev = null;
        Node current = head;
        Node next = null;
        while (current != null){
            // stores next node
            next = current.getNext();
            // reverses pointer of current node
            current.setNext(prev);
            // moves prev to current node
            prev = current;
            // moves current to next node
            current = next;
        }
        // updates head to the new head of the reversed list
        head = prev;
    }

}