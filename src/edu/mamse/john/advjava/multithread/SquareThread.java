package edu.mamse.john.advjava.multithread;

public class SquareThread extends Thread{
	private int number;

	public SquareThread(int number) {
		super();
		this.number = number;
	}
	@Override
	public void run() {
        int square = number * number;
        System.out.println("Square of " + number + " = " + square);
    }
}
