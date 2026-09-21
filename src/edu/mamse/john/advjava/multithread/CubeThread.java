package edu.mamse.john.advjava.multithread;

public class CubeThread extends Thread {
	private int number;

	public CubeThread(int number) {
		super();
		this.number = number;
	}
	@Override
    public void run() {
        int cube = number * number * number;
        System.out.println("Cube of " + number + " = " + cube);
    }
}
