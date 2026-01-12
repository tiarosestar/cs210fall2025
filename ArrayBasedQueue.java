public class ArrayBasedQueue implements QueueADT {

    private int[] queue;
    private int front;
    private int rear;
    private int size;
    private final int capacity;

    //Constructor
    public ArrayBasedQueue(int capacity) {
        this.capacity = capacity;
        queue = new int[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }

    @Override
    public void offer(int element) {
        if(isFull()){
            throw new IllegalStateException("CANNOT PERFORM OFFER OPERATION-THE QUEUE IS ALREADY FULL");
        }
        // moves rear pointer forward or wraps back to start of array
        rear = (rear + 1) % capacity; 
        queue[rear] = element;
        size++;

    }

    @Override
    public int poll() {
        if(isEmpty()){
            throw new IllegalStateException("CANNOT PERFORM POLL OPERATION-THE QUEUE IS EMPTY");
        }
        int removed = queue[front];
        // moves front pointer forward or wraps back to start of array
        front = (front + 1) % capacity; 
        size--;
        return removed;
    }


    @Override
    public int peek() {
        if(isEmpty()){
            throw new IllegalStateException("CANNOT PERFORM PEEK OPERATION-THE QUEUE IS EMPTY");
        }
        return queue[front];
    }


    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public boolean isFull() {
        return size == capacity;
    }

}
