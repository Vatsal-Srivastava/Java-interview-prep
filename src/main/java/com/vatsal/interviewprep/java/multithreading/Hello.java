package com.vatsal.interviewprep.java.multithreading;

public class Hello {

	public static void main(String[] args) {
//		System.out.println("Hello World");
		
		//Extends Thread ->
		WorldExThread worldExThread = new WorldExThread();
		worldExThread.start();
		
		//Implements Runnable -> 
		WorldRunnable worldRunnable = new WorldRunnable();
		Thread t1 = new Thread(worldRunnable);
		t1.start();
		
		
		System.out.println(Thread.currentThread().getName());
		for (int i = 0; i < 10000; i++) {
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			System.out.println("Hello");
		}
	}

}
