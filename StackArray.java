// ============================================
// PRACTICAL 3 - Exercise 1: Basic Stack
// IT1170 - Data Structures and Algorithms
// ============================================

class StackArray {
    private int[] stackArr;
    private int top;
    private int maxSize;

    // Constructor
    public StackArray(int size) {
        maxSize = size;
        stackArr = new int[maxSize];
        top = -1; // empty stack starts at -1
    }

    // PUSH - add item to top
    public void push(int item) {
        if (isFull()) {
            System.out.println("Stack is full");
        } else {
            stackArr[++top] = item; // move up first, then store
        }
    }

    // POP - remove from top
    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return -99;
        } else {
            return stackArr[top--]; // take value first, then move down
        }
    }

    // PEEK - just look at top, don't remove
    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return -99;
        } else {
            return stackArr[top]; // just read, no movement
        }
    }

    // isEmpty - is top below zero?
    public boolean isEmpty() {
        return (top == -1);
    }

    // isFull - is top at last index?
    public boolean isFull() {
        return (top == maxSize - 1);
    }

    // getCount - how many items?
    public int getCount() {
        return (top + 1);
    }

    // display - print all items
    public void display() {
        System.out.print("Stack elements: ");
        for (int i = 0; i <= top; i++) {
            System.out.print(stackArr[i] + " ");
        }
        System.out.println();
    }

    // MAIN - test everything
    public static void main(String[] args) {
        StackArray stack = new StackArray(10);

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.display();                                        // Stack elements: 10 20 30

        System.out.println("Peek: " + stack.peek());           // Peek: 30

        System.out.println("Popped: " + stack.pop());          // Popped: 30
        stack.display();                                        // Stack elements: 10 20

        System.out.println("Is stack empty? " + stack.isEmpty()); // false
        System.out.println("Is stack full? " + stack.isFull());   // false
        System.out.println("Count: " + stack.getCount());         // 2
    }
}
