package com.vatsal.interviewprep.java.multithreading.executorframework;

import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public class CountDownLatchDemo {

	public static void main(String[] args) throws InterruptedException, ExecutionException {
		int numberOfservices = 3;
		ExecutorService executor = Executors.newFixedThreadPool(numberOfservices);
//		Future<String> future1 = executor.submit(new DependentService());
//		Future<String> future2 = executor.submit(new DependentService());
//		Future<String> future3 = executor.submit(new DependentService());
		
//		future1.get();
//		future2.get();
//		future3.get();
		
		CountDownLatch latch = new CountDownLatch(numberOfservices); //Also works for thread
		executor.submit(new DependentService(latch));  
		executor.submit(new DependentService(latch));  
		executor.submit(new DependentService(latch)); 
		latch.await(5, TimeUnit.SECONDS);
		                                          
		System.out.println("All dependent services finished, Starting main service....");
		executor.shutdown();
	}
}

class DependentService implements Callable<String>{

	private final CountDownLatch latch;
	
	DependentService(CountDownLatch latch) {
		this.latch = latch;
	}
	
	@Override
	public String call() throws Exception {
		try {
			Thread.sleep(6000);
			System.out.println(Thread.currentThread().getName() + " service started");
		} finally {
			latch.countDown();
		}
		return "ok";
	}
}
