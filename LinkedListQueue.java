import java.util.NoSuchElementException;

public class LinkedListQueue {
    private static class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node front;
    private Node rear;
    private int size;

    public LinkedListQueue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    public void enqueue(int data) {
        Node newNode = new Node(data);
        if(isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }

    public int dequeue() {
        if(isEmpty()) {
            throw new NoSuchElementException("Queue is empty. Cannot dequeue.");
        }
        int removedData = front.data;
        front = front.next;

        if(front == null) {
            rear = null;
        }
        size--;
        return removedData;
    }

    public int peek() {
        if(isEmpty()) {
            throw new NoSuchElementException("Queue is empty. Cannot dequeue.");
        }
        return front.data;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public int size() {
        return size;
    }

    public static void main(String[] args) {
        LinkedListQueue queue = new LinkedListQueue();
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        System.out.println("Front element (peek): " + queue.peek());
        System.out.println("Dequeued element (peek): " + queue.dequeue());
        System.out.println("Dequeued element (peek): " + queue.dequeue());
        System.out.println("Front element (peek): " + queue.peek());
        System.out.println("Queue size: " + queue.size());
    }
}
