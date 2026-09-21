package edu.mamse.john.advjava.stackqueue;

import java.util.Scanner;

public class StackQueueDemo {
	public static void example() {
		Scanner sc = new Scanner(System.in);

        Stack stack = new Stack(5);
        Queue queue = new Queue(5);

        int choice, value;

        do {
            System.out.println("\n===== STACK AND QUEUE =====");
            System.out.println("1. Stack - Push");
            System.out.println("2. Stack - Pop");
            System.out.println("3. Stack - Peek");
            System.out.println("4. Stack - Display");
            System.out.println("5. Queue - Enqueue");
            System.out.println("6. Queue - Dequeue");
            System.out.println("7. Queue - Peek");
            System.out.println("8. Queue - Display");
            System.out.println("9. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter value to push: ");
                    value = sc.nextInt();
                    stack.push(value);
                    break;

                case 2:
                    stack.pop();
                    break;

                case 3:
                    stack.peek();
                    break;

                case 4:
                    stack.display();
                    break;

                case 5:
                    System.out.print("Enter value to enqueue: ");
                    value = sc.nextInt();
                    queue.enqueue(value);
                    break;

                case 6:
                    queue.dequeue();
                    break;

                case 7:
                    queue.peek();
                    break;

                case 8:
                    queue.display();
                    break;

                case 9:
                    System.out.println("Program terminated.");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 9);

        sc.close();
	}
}
