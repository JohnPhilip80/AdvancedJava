package edu.mamse.john.advjava.stackqueue;

//Stack class
public class Stack {
	private int[] stack;
	private int top;
	private int size;
	Stack(int size) {
		this.size = size;
		stack = new int[size];
		top = -1;
	}
	//Push operation
	void push(int value) {
		if (top == size - 1) {
			System.out.println("Stack Overflow!");
		} 
		else {
			stack[++top] = value;
			System.out.println(value + " pushed into stack.");
		}
	}
	//Pop operation
	void pop() {
        if (top == -1) {
            System.out.println("Stack Underflow!");
        } else {
            System.out.println(stack[top] + " popped from stack.");
            top--;
        }
    }
	// Peek operation
    void peek() {
        if (top == -1) {
            System.out.println("Stack is empty.");
        } else {
            System.out.println("Top element: " + stack[top]);
        }
    }
    // Display operation
    void display() {
        if (top == -1) {
            System.out.println("Stack is empty.");
        } else {
            System.out.println("Stack elements:");

            for (int i = top; i >= 0; i--) {
                System.out.println(stack[i]);
            }
        }
    }
}
