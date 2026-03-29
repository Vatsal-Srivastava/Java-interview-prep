package com.vatsal.interviewprep.java.multithreading.practicetask.ExecutorService_Basics_Thread_Pooling;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ExecutorBasicsDemo {
	public static void main(String[] args) throws InterruptedException {
		ExecutorService xs =  Executors.newFixedThreadPool(3);
		
		for(int i=1;i<=5;i++) {
			int taskId = i;
			xs.submit(()->{
				System.out.println("Task "+taskId+" started on "+Thread.currentThread().getName());
				try {
					Thread.sleep(5000);
				} catch (InterruptedException e) {
					Thread.currentThread().interrupt();
					e.printStackTrace();
				}
				System.out.println("Task "+taskId+" completed by "+Thread.currentThread().getName());
			});
		}
		
		xs.shutdown();
		
		if(xs.awaitTermination(5, TimeUnit.SECONDS)) {
			System.out.println("All tasks finished");
		} else {
			System.out.println("Timeout - forcing Shutdown");
			xs.shutdownNow();
		}
	}
}
