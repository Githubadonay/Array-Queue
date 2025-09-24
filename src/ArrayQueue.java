/*class ArrayQueue {
    private String[] queue;
    private int front;
    private int rear;
    private int capacity;   
    private int size;

    public ArrayQueue(int capacity) {
        queue = new String[capacity];
        this.capacity = capacity;
        front = 0;   // start of queue
        rear = -1;   // no elements yet
        size = 0;
    }
  
    // Insert an element at the rear
    public void enQueue(String value) {
       
    }
  
    // Remove an element from the front
    public String deQueue() {
        
    }
  
    // Peek front element
    public String front() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return "";
        }
        return queue[front];
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public String toString() {
        if (isEmpty()) {
            return "Queue is empty";
        }
        StringBuilder contents = new StringBuilder();
        for (int i = front; i <= rear; i++) {
            contents.append(queue[i]).append(" ");
        }
        return contents.toString().trim();
    }
}
*/