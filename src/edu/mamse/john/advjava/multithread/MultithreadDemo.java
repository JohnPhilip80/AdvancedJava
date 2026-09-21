package edu.mamse.john.advjava.multithread;

public class MultithreadDemo {
	public static void example() {
		RandomNumberThread randomThread = new RandomNumberThread();
		randomThread.start();
	}
}
