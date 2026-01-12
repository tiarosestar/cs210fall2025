public class ArrayBasedList implements ListADT {
    private String[] array;
    private int capacity;
    private int size;

    public ArrayBasedList(int capacity){
        this.capacity = capacity;
        array = new String[capacity];
        this.size = 0;
    }
    // Inserts the specified string at the specified index
    @Override
    public boolean add(int index, String s) {
        if(index < 0 || index > size){
            return false;
        }
        // resizes the array if array is full
        if(size == capacity){
            capacity = capacity * 2;
            String[] newArray = new String[capacity];
            for(int i = 0; i < size; i++){
                newArray[i] = array[i];
            }
            array = newArray;
        }
        // shifts element at index and subsequent elements to the right
        for(int i = size; i > index; i--){
            array[i] = array[i-1];
        }
        // inserts element at index
        array[index] = s;
        size++;
        return true;
    }

    // Removes and returns the string at the specified index
    @Override
    public String remove(int index) {
        if(index < 0 || index >= size){
            return "";
        }
        String removedElement = array[index];
        // shifts all elements after index to the left
        for(int i = index; i < size-1; i++){
            array[i] = array[i+1];
        }
        // clears the last element
        array[size-1] = null;
        size--;
        return removedElement;
    }

    // Removes all elements from the list
    @Override
    public void clear() {
        for(int i = 0; i < size; i++){
            array[i] = "";
        }
        size = 0;
    }

    // Returns a string representation of the list with elements separated by the given separator
    @Override
    public String print(String sep) {
        String sepArray = "";
        for(int i = 0; i < size; i++){
            sepArray += array[i];
            // appends the separator if current element is not the last element
            if(i != size-1){
                sepArray += sep;
            }
        }
        return sepArray;
    }

    // Retrieves the string at the specified index
    @Override
    public String getIndex(int index) {
        if(index < 0 || index >= size){
            throw new IndexOutOfBoundsException("Invalid index: -1");
        }
        return array[index];
    }

    // Returns the number of elements currently stored in the list
    @Override
    public int size() {
        return size;
    }

    // Determines whether the specified string exists in the list
    @Override
    public boolean contains(String s) {
        for(int i = 0; i < size; i++){
            if(array[i].equals(s)){
                return true;
            }
        }
        return false;
    }

    // Returns the index of the first occurrence of the specified string in the list
    @Override
    public int indexOf(String s) {
        for(int i = 0; i < size; i++){
            if(array[i].equals(s)){
                return i;
            }
        }
        return -1;
    }

    // Replaces the element at the specified position in this list with the given string
    @Override
    public boolean set(int index, String s) {
        if(index < 0 || index >= size){
            return false;
        }
        array[index] = s;
        return true;
    }

    // Reverses the order of all elements in the list
    @Override
    public void reverse() {
        // in-place reversal method
        int start = 0;
        int end = size-1;
        while(start < end){
            // swaps elements at start and end indices
            String temp = array[start];
            array[start] = array[end];
            array[end] = temp;
            // moves the indices toward the center
            start++;
            end--;
        }
    }
    
}