package com.vatsal.interviewprep.java.multithreading.executorframework;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class CompletableFutureDemo {

	public static void main(String[] args) {
		CompletableFuture<String> CF = CompletableFuture.supplyAsync(()-> {
			try {
				Thread.sleep(5000);
				System.out.println("Worker Thread");
			} catch (Exception e) {
			}
			return "ok";
		});
		String s;
		try {
			s = CF.get(); //Calling this because above CF is a daemon thread which means if we dont call this "Main" will get printed and code will terminate Worker Thread with it
			//# join also works
//			CF.getNow("DEFAULT VALUE") this value will return if task in CF is not executed yet
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
		System.out.println("Main");
		
		
//		CompletableFuture.allOf(CF1, CF2, CF3); return new CF when all these are completed
		//.thenApply((x)->{x+x}) after CF completions operations mentioned here are applied to .get() part
		//.orTimeout
		//Pass executor in second param in supllyAsync() to use only his threads or by default it will be daemon thread  
		
		
//		Asynchronous execution → task runs in a separate thread.
//
//		Non-blocking → main thread continues.
//
//		Functional style chaining → combine multiple dependent or independent async tasks.
//
//		Better than Future → supports callbacks, chaining, exception handling, combining results.
//		
//		Function	                Purpose
//		thenApply(fn)	            Transform the result of the future
//		thenAccept(consumer)	    Consume result, no return
//		thenRun(runnable)	        Run a task after completion, no result
//		thenCombine(future2, fn)	Combine results of 2 futures
//		exceptionally(fn)	        Handle exceptions
//		handle(fn)	                Handle result + exception
	}

}
