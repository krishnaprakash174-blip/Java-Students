public class CircularQueue {
    private int[] queue;
    private int front;
    private int rear;
    private int capacity;

    public CircularQueue(int size) {
        capacity = size;
        queue = new int[capacity];
        front = -1;
        rear = -1;
    }

    public boolean isFull() {
        return (rear + 1) % capacity == front;
    }

    public boolean isEmpty() {
        return front == -1;
    }

    public void insert(int item) {
        if(isFull()) {
            System.out.println("Queue Overflow! Cannot insert " + item);
            return;
        }

        if(isEmpty()) {
            front = 0;
        }

        rear = (rear + 1) % capacity;
        queue[rear] = item;
        System.out.println("Inserted: " + item);
    }

    public int delete() {
        if(isEmpty()) {
            System.out.println("Queue Underflow! Queue is empty.");
            return -1;
        }
        int deletedItem = queue[front];

        if(front == rear) {
            front = -1;
            rear = -1;
        } else {
            front = (front + 1) % capacity;
        }
        System.out.println("Deleted: " + deletedItem);
        return deletedItem;
    }

    public void display() {
        if(isEmpty()) {
            System.out.println("Queue is empty.");
            return;
        }

        System.out.print("Queue elements: ");
        int i = front;
        while(i != rear) {
            System.out.print(queue[i] + " ");
            i = (i + 1) % capacity;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        CircularQueue circularQueue = new CircularQueue(5);

        circularQueue.insert(10);
        circularQueue.insert(20);
        circularQueue.insert(30);
        circularQueue.insert(40);
        circularQueue.insert(50); // Queue is full here

        circularQueue.display();

        circularQueue.insert(60); // This will cause overflow


        circularQueue.delete();
        circularQueue.delete();

        circularQueue.display();

        circularQueue.insert(60);
        circularQueue.insert(70); // Queue is full here

        circularQueue.display();
    }
}