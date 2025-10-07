package com.vatsal.interviewprep.java.multithreading.executorframework;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class ScheduledExecutorServiceDemo {

	public static void main(String[] args) {
		ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
		scheduler.schedule(() -> System.out.println("Task Executed after 5 second delay !"), 5, TimeUnit.SECONDS); // Goes
																													// into
																													// Queue
																													// directly

		scheduler.scheduleAtFixedRate(() -> System.out.println("Task Executed after every 5 second delay !"), 5, 5,
				TimeUnit.SECONDS);// Does not go into queue directly only after 5 sec
		//Task overlaps if task time is more that period time

		ScheduledFuture<?> scheduleWithFixedDelay = scheduler.scheduleWithFixedDelay(() -> System.out.println("Task Executed after every 5 second delay !"), 5, 5,
				TimeUnit.SECONDS);
		//Task does not overlap after one task is completed there is a delay for 5 sec
		
		scheduler.schedule(() -> {
			System.out.println("Initiating Shutdown ...");
			scheduler.shutdown();//Used for scheduleAtfixedrate if we directly used shutdown then schedule at fixed rate wont work
		}, 30, TimeUnit.SECONDS);
//		scheduler.shutdown();
		
		
		
		ExecutorService cacheExecuter = Executors.newCachedThreadPool();
		//used for short lived task and variable load
//		Executors.newCachedThreadPool() creates a thread pool that:
//
//			Creates new threads as needed.
//
//			Reuses previously constructed threads when they are available.
//
//			Terminates threads that have been idle for 60 seconds automatically to save resources.
	}

}
