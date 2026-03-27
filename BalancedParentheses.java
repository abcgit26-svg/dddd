// ============================================
// PRACTICAL 3 - Exercise 3: Balanced Parentheses
// IT1170 - Data Structures and Algorithms
// ============================================

import java.util.Scanner;

class BalancedParentheses {
    private char[] stackArr;
    private int top;
    private int maxSize;

    // Constructor
    public BalancedParentheses(int size) {
        maxSize = size;
        stackArr = new char[maxSize];
        top = -1;
    }

    // push
    public void push(char c) {
        stackArr[++top] = c;
    }

    // pop
    public char pop() {
        return stackArr[top--];
    }

    // isEmpty
    public boolean isEmpty() {
        return (top == -1);
    }

    // isBalanced - main checking method
    // Opening bracket -> push it
    // Closing bracket -> pop and check if it matches
    // At end if stack empty = balanced
    public boolean isBalanced(String str) {
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);

            // Opening bracket - push
            if (c == '(' || c == '{' || c == '[') {
                push(c);
            }
            // Closing bracket - pop and match
            else if (c == ')' || c == '}' || c == ']') {
                if (isEmpty()) return false; // nothing to match
                char popped = pop();
                if (c == ')' && popped != '(') return false;
                if (c == '}' && popped != '{') return false;
                if (c == ']' && popped != '[') return false;
            }
        }
        return isEmpty(); // if empty = all matched = balanced
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an expression with parentheses: ");
        String input = sc.nextLine();

        BalancedParentheses bp = new BalancedParentheses(input.length());

        if (bp.isBalanced(input)) {
            System.out.println("The expression has balanced parentheses.");
        } else {
            System.out.println("The expression has imbalanced parentheses.");
        }
    }
}
