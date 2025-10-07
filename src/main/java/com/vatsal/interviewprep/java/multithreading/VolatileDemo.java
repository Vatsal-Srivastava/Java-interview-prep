package com.vatsal.interviewprep.java.multithreading;



class SharedObj{
	private volatile boolean flag = false;
	
	public void setFlagTrue() {
		System.out.println("Writer Thread made the flag true.");
		flag = true;
	}
	
	public void printIfFlagTrue() {
		//Each Thread has a local cache even though the flag is now true, Below Thread will read it as false because it is called by a different Thread which was stuck(intentionally)
		//volatile keyword fixes it
		while(!flag) {
			// do nothing
//			System.out.println("Stuck in while Loop");
		}
		System.out.println("Flag is true !!");
	}
}

public class VolatileDemo {

	public static void main(String[] args) {
		SharedObj obj = new SharedObj();
		Thread writer = new Thread(()->{
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				e.printStackTrace();
			}
			obj.setFlagTrue();
		},"Writer");
		Thread reader = new Thread(()->{
			obj.printIfFlagTrue();
		}, "Reader");
		
		writer.start();
		reader.start();
	}

	
//	
//	1️⃣ What’s happening
//
//	In your code:
//
//	while(!flag) {
//	    // do nothing
//	//  System.out.println("Stuck in while Loop");
//	}
//
//
//	flag is a regular boolean, not volatile.
//
//	In Java, each thread may cache variables locally (CPU cache / register).
//
//	Without volatile, the JVM/CPU is allowed to assume flag doesn’t change in the loop, because nothing in that thread writes to it.
//
//	This is called loop hoisting / optimization.
//
//	So the Reader thread may never see flag = true → gets stuck in an infinite loop.
//
//	2️⃣ Why uncommenting System.out.println fixes it
//	while(!flag) {
//	    System.out.println("Stuck in while Loop");
//	}
//
//
//	Printing is a synchronized I/O operation, which flushes the CPU cache.
//
//	The JVM also cannot optimize away reads of flag because println might depend on it.
//
//	Therefore, each iteration actually reads flag from main memory → sees true → loop exits.
//
//	✅ This is why your code suddenly works when the SOP is uncommented.
}
