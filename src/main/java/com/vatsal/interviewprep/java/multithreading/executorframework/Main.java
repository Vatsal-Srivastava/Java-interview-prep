package com.vatsal.interviewprep.java.multithreading.executorframework;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {

	public static void main(String[] args) {
		long startTime =  System.currentTimeMillis(); //from 1 Jan 1970
		Thread[] threads = new Thread[9];
		ExecutorService executor = Executors.newFixedThreadPool(9);
//		Executors.newSingleThreadExecutor();
		for (int i = 1; i < 10; i++) {
			int number  = i;
			executor.submit(() -> {
				long result = factorial(number);
				System.out.println(result);
			});
//			threads[i-1] = new Thread(() -> {
//				long result = factorial(number);
//				System.out.println(result);
//			} ,"Thread 1");
//			threads[i-1].start();
		}
		
//		for(Thread thread: threads) {
//			try {
//				thread.join();
//			} catch (InterruptedException e) {
//				Thread.currentThread().interrupt();
//			}
//		}
		executor.shutdown();
		try {
			while(!executor.awaitTermination(10, TimeUnit.MILLISECONDS)) {
				System.out.println("Waiting...");
			}
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("Total Time : " + (System.currentTimeMillis() - startTime));
	}
	
	private static long factorial(int n) {
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		long result = 1;
		for(int i=1;i<=n;i++) {
			result *= i;
		}
		return result;
	}

}
