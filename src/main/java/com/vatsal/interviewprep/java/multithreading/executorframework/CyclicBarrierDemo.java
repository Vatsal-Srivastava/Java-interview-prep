package com.vatsal.interviewprep.java.multithreading.executorframework;

import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class CyclicBarrierDemo {

	public static void main(String[] args) {
		int numberOfservices = 5;
		ExecutorService executor = Executors.newFixedThreadPool(numberOfservices);
		
		CyclicBarrier barrier = new CyclicBarrier(numberOfservices); //Also works for thread
		executor.submit(new DependentService2(barrier));  
		executor.submit(new DependentService2(barrier));  
		executor.submit(new DependentService2(barrier)); 
		executor.submit(new DependentService2(barrier)); 
		executor.submit(new DependentService2(barrier)); 
		executor.shutdown();
		System.out.println("Executor Shutdown");
//		barrier.reset();
//		barrier.getParties();
//		barrier.getNumberWaiting();
		
	}
}

class DependentService2 implements Callable<String>{

	private final CyclicBarrier barrier;
	
	DependentService2(CyclicBarrier barrier) {
		this.barrier = barrier;
	}
	
	@Override
	public String call() throws Exception {
			try {
				System.out.println(Thread.currentThread().getName() + " service started");
				Thread.sleep(2000);
				System.out.println(Thread.currentThread().getName() + " is waiting at the barrier");
				barrier.await();
				//waits until all parties has invoked on this barrier not for next line only for other threads main thread will not wait
			} finally {
				System.out.println("Barrier Crossed");
				//does not work if number of services is given 1 because only 1 thread is there 
				//now when number of services is 5 we see barrier working
			}
		
		return "ok";
	}
}
