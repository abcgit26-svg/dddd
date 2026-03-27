// ============================================
// PRACTICAL 4 - Exercise 1: Basic Linear Queue
// IT1170 - Data Structures and Algorithms
// ============================================

class QueueArray {
    private int[] queArr;
    private int front;
    private int rear;
    private int nItems;
    private int maxSize;

    // Constructor
    public QueueArray(int size) {
        maxSize = size;
        queArr = new int[maxSize];
        front = 0;
        rear = -1;   // same idea as stack top = -1
        nItems = 0;
    }

    // INSERT - add to rear
    public void insert(int item) {
        if (isFull()) {
            System.out.println("Queue is full");
        } else {
            queArr[++rear] = item; // rear moves up first, then store
            nItems++;
        }
    }

    // REMOVE - take from front
    public int remove() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return -99;
        } else {
            nItems--;
            return queArr[front++]; // take first, then front moves up
        }
    }

    // PEEKFRONT - just look at front
    public int peekFront() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return -99;
        } else {
            return queArr[front]; // just read, no movement
        }
    }

    // isEmpty - no items left
    public boolean isEmpty() {
        return (nItems == 0);
    }

    // isFull - rear at last index (linear queue)
    public boolean isFull() {
        return (rear == maxSize - 1);
    }

    // getCount - return nItems
    public int getCount() {
        return nItems;
    }

    // display - print all items
    public void display() {
        System.out.print("Queue elements: ");
        for (int i = front; i <= rear; i++) {
            System.out.print(queArr[i] + " ");
        }
        System.out.println();
    }

    // MAIN - test everything
    public static void main(String[] args) {
        QueueArray queue = new QueueArray(10);

        queue.insert(10);
        queue.insert(20);
        queue.insert(30);
        queue.display();                                              // Queue elements: 10 20 30

        System.out.println("Removed: " + queue.remove());            // Removed: 10
        queue.display();                                              // Queue elements: 20 30

        System.out.println("Front Element: " + queue.peekFront());   // Front Element: 20
        System.out.println("Queue Count: " + queue.getCount());       // Queue Count: 2
    }
}
