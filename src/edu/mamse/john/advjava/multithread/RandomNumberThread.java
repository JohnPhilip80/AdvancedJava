package edu.mamse.john.advjava.multithread;

import java.util.Random;

public class RandomNumberThread extends Thread{
	@Override
    public void run() {
        Random random = new Random();
        for (int i = 1; i <= 10; i++) {
            int number = random.nextInt(100);
            System.out.println("\nGenerated Number: " + number);
            if (number % 2 == 0) {
                // Create and start square thread
                SquareThread squareThread = new SquareThread(number);
                squareThread.start();
            } else {
                // Create and start cube thread
                CubeThread cubeThread = new CubeThread(number);
                cubeThread.start();
            }
            try {
                // Wait for 1 second
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted.");
            }
        }
    }
	
}
