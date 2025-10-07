package com.vatsal.interviewprep.java.multithreading;

public class WorldExThread extends Thread {

	@Override
	public void run() {
		for (int i = 0; i < 10000; i++) {
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			System.out.println("World Extends Thread");
		}
	}
}
