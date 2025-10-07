package com.vatsal.interviewprep.java.multithreading.executorframework;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public class Main2 {

	public static void main(String[] args) throws InterruptedException, ExecutionException {
		ExecutorService executor = Executors.newFixedThreadPool(2);
		Future<Integer> submit = executor.submit(()-> 1+2);
		Integer i = submit.get();
		System.out.println("Sum is : "+i);
		executor.shutdown();
		System.out.println(executor.isShutdown());
//		Thread.sleep(1);
		System.out.println(executor.isTerminated());
		
		
		
		Callable<Integer> c1 = () -> {Thread.sleep(1000);System.out.println("Task 1"); return 1;}; //with this we know that invokeAll waits for all string to get over
		Callable<Integer> c2 = () -> {Thread.sleep(3000);System.out.println("Task 2"); return 2;};
		Callable<Integer> c3 = () -> {Thread.sleep(3000);System.out.println("Task 3"); return 3;};
		List<Callable<Integer>> taskList=  Arrays.asList(c1,c2,c3);
		ExecutorService executor2 = Executors.newFixedThreadPool(3);
		List<Future<Integer>> allFuture = executor2.invokeAll(taskList, 1, TimeUnit.SECONDS);
		
		for(Future<Integer> future : allFuture) {
//			System.out.println("Future gets us : "+ (future.isCancelled()? "Future Got Cancelled due to timeout" : future.get()));
			//OR
			
			try {
				System.out.println("Future gets us : "+future.get());
//				future.isDone();//boolean return true if future is competed or exception is thrown both
//				future.cancel(true); //Cancels future on execution
//				true → If the task is currently running, it will be interrupted (if it’s interruptible, e.g., blocked on sleep(), wait(), IO).
//
//				false → Task already running will continue; only pending tasks in the queue will be dropped.
//				future.isCancelled();
			} catch (CancellationException e) {
				System.out.println("Future Got cancelled due to timeout");
			}
		}
		executor2.shutdown();
		System.out.println("Prints After InvokeAll has completed all Threads");
		
		
		
		
		Callable<Integer> c4 = () -> {Thread.sleep(3000);System.out.println("Task 4"); return 4;};
		Callable<Integer> c5 = () -> {Thread.sleep(3000);System.out.println("Task 5"); return 5;};
		Callable<Integer> c6 = () -> {Thread.sleep(3000);System.out.println("Task 6"); return 6;};
		List<Callable<Integer>> taskList2 =  Arrays.asList(c4,c5,c6);
		ExecutorService executor3 = Executors.newFixedThreadPool(2);
		Integer anyFutureResult = executor3.invokeAny(taskList2); //Give Result of task which got completed first and will cancel other tasks
		System.out.println("Task that got completed first in invokeAny() function is Task "+anyFutureResult);
		executor3.shutdown();
	}

}
