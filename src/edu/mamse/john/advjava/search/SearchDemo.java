package edu.mamse.john.advjava.search;

import java.util.Scanner;

public class SearchDemo {
	// Sequential Search
    static int sequentialSearch(int[] arr, int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                return i;
            }
        }
        return -1;
    }

    // Binary Search
    // Array must be sorted before performing binary search
    static int binarySearch(int[] arr, int key) {
        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid] == key) {
                return mid;
            } else if (arr[mid] < key) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return -1;
    }

    // Selection Sort
    static void selectionSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {

            int minIndex = i;

            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            // Swap
            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }
    }

    // Insertion Sort
    static void insertionSort(int[] arr) {

        for (int i = 1; i < arr.length; i++) {

            int key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
        }
    }

    // Display array
    static void display(int[] arr) {
        for (int value : arr) {
            System.out.print(value + " ");
        }
        System.out.println();
    }

    // Copy array
    static int[] copyArray(int[] arr) {
        int[] copy = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            copy[i] = arr[i];
        }

        return copy;
    }

    public static void example() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter " + n + " elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("\nOriginal Array:");
        display(arr);

        // Sequential Search
        System.out.print("\nEnter element for Sequential Search: ");
        int key = sc.nextInt();

        int position = sequentialSearch(arr, key);

        if (position != -1) {
            System.out.println("Element found at position: " + (position + 1));
        } else {
            System.out.println("Element not found.");
        }

        // Selection Sort
        int[] selectionArray = copyArray(arr);

        selectionSort(selectionArray);

        System.out.println("\nArray after Selection Sort:");
        display(selectionArray);

        // Binary Search
        System.out.print("\nEnter element for Binary Search: ");
        key = sc.nextInt();

        position = binarySearch(selectionArray, key);

        if (position != -1) {
            System.out.println("Element found at position: "
                    + (position + 1));
        } else {
            System.out.println("Element not found.");
        }

        // Insertion Sort
        int[] insertionArray = copyArray(arr);

        insertionSort(insertionArray);

        System.out.println("\nArray after Insertion Sort:");
        display(insertionArray);

        sc.close();
    }
}
