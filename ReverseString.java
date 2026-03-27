// ============================================
// PRACTICAL 3 - Exercise 2: Reverse a String
// IT1170 - Data Structures and Algorithms
// ============================================

import java.util.Scanner;

class ReverseString {
    private char[] stackArr;
    private int top;
    private int maxSize;

    // Constructor - stores CHAR not int
    public ReverseString(int size) {
        maxSize = size;
        stackArr = new char[maxSize];
        top = -1;
    }

    // push character
    public void push(char c) {
        if (top < maxSize - 1)
            stackArr[++top] = c;
    }

    // pop character
    public char pop() {
        if (top == -1) return ' ';
        return stackArr[top--];
    }

    // isEmpty
    public boolean isEmpty() {
        return (top == -1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        // Create stack same size as string
        ReverseString stack = new ReverseString(input.length());

        // Push every character into stack
        for (int i = 0; i < input.length(); i++) {
            stack.push(input.charAt(i));
        }

        // Pop every character = comes out reversed (LIFO)
        System.out.print("Reversed string: ");
        while (!stack.isEmpty()) {
            System.out.print(stack.pop());
        }
        System.out.println();
    }
}
