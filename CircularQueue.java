// ============================================
// PRACTICAL 4 - Exercise 2: Circular Queue
// IT1170 - Data Structures and Algorithms
// ============================================

import java.util.Scanner;

class CircularQueue {
    private int[] queArr;
    private int front;
    private int rear;
    private int nItems;
    private int maxSize;

    // Constructor
    public CircularQueue(int size) {
        maxSize = size;
        queArr = new int[maxSize];
        front = 0;
        rear = -1;
        nItems = 0;
    }

    // INSERT with wrap around
    // KEY DIFFERENCE from linear:
    // if rear hits end, reset rear to -1 first, then ++rear puts it at 0
    public void insert(int item) {
        if (isFull()) {
            System.out.println("Queue is full");
        } else {
            if (rear == maxSize - 1)  // reached end of array
                rear = -1;            // wrap back to start
            queArr[++rear] = item;
            nItems++;
        }
    }

    // REMOVE with wrap around
    // KEY DIFFERENCE from linear:
    // after front++, if front hits end, reset to 0
    public int remove() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return -99;
        } else {
            int temp = queArr[front++]; // take value first
            if (front == maxSize)       // reached end of array
                front = 0;             // wrap back to start
            nItems--;
            return temp;
        }
    }

    // PEEKFRONT with wrap around check
    public int peekFront() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return -99;
        }
        int peekIndex = front;
        if (peekIndex == maxSize)
            peekIndex = 0;
        return queArr[peekIndex];
    }

    // isEmpty - same as linear
    public boolean isEmpty() {
        return (nItems == 0);
    }

    // isFull - KEY DIFFERENCE from linear!
    // circular uses nItems, NOT rear position
    public boolean isFull() {
        return (nItems == maxSize);
    }

    // getCount
    public int getCount() {
        return nItems;
    }

    // MAIN - test circular behavior with user input
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of the circular queue: ");
        int size = sc.nextInt();
        CircularQueue cq = new CircularQueue(size);

        // Fill all slots
        for (int i = 0; i < size; i++) {
            System.out.print("Enter element to insert: ");
            cq.insert(sc.nextInt());
        }

        // Try inserting when full - shows it is full
        System.out.print("Enter new element to insert: ");
        int val = sc.nextInt();
        if (cq.isFull()) {
            System.out.println("Queue is full");
            // Remove one to make space
            System.out.println("Removing: " + cq.remove());
        }

        // Insert after removal - shows circular behavior (reuses freed space)
        System.out.print("Enter new element to insert: ");
        cq.insert(sc.nextInt());

        // Try one more
        System.out.print("Enter another element to insert: ");
        int another = sc.nextInt();
        cq.insert(another);
        if (cq.isFull()) {
            System.out.println("Queue is full");
        }
    }
}
