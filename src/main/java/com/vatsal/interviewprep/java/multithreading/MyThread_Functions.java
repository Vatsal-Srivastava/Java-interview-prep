package com.vatsal.interviewprep.java.multithreading;

import java.util.Iterator;

public class MyThread_Functions extends Thread {

	public MyThread_Functions(String name) {
		super(name);
	}

//  Thread LifeCycle
//	@Override
//	public void run() {
//		System.out.println("RUNNING");
//		try {
//			Thread.sleep(2000);
//		} catch (InterruptedException e) {
//			e.printStackTrace();
//		}
//	}
//
//	public static void main(String[] args) throws InterruptedException {
//		MyThread t1 = new MyThread("Vatsal");
//		System.out.println(t1.getState());
//		t1.start();
//		System.out.println(t1.getState());
//		Thread.sleep(100);
//		System.out.println(t1.getState());
//		t1.join(); //Waits for t1 thread to finish
//		System.out.println(t1.getState());
//	}

//	@Override
//	public void run() {
//		System.out.println("Thread is Running.....");
//		for(int i=1;i<=10;i++) {
//			String a = " ";
//			for (int j = 0; j < 100; j++) {
//				a+="a";
//			}
//			System.out.println(Thread.currentThread().getName()+" - Priority = "+Thread.currentThread().getPriority()+"- count = "+i);
////			Uncomment above for Priority example
//			Thread.yield(); 
//			//yield = a hint to the scheduler that the current thread is willing to yield
////			its current use of processor
//			//Scheduler is Free to ignore this hint
//			try {
//				Thread.sleep(1000);
////				System.out.println();
//			} catch (InterruptedException e) {
//				e.printStackTrace();
//			}
////			System.out.println(i);
//			
//		}
//	}

//	public static void main(String[] args) throws InterruptedException {
	// start, run, sleep, join, setPriority, interrupt, yield, setDaemon
//		MyThread t1 = new MyThread("Low Priority Thread");
//		MyThread t2 = new MyThread("Medium Priority Thread");
//		MyThread t3 = new MyThread("High Priority Thread");
//		t1.setPriority(Thread.MIN_PRIORITY);
//		t2.setPriority(Thread.NORM_PRIORITY);
//		t3.setPriority(Thread.MAX_PRIORITY);
//		t1.start();
//		t2.start();
//		t3.start();
//		t1.start();
//		Thread.sleep(5000);
//		t1.interrupt();
//		t1.join();
	// minpriority = 1; normPriority = 5; maxPriority = 10
//		System.out.println("Print After Thread is Finish");
	// Result will be mixed somewhere medium and low will be before High, or low
	// before medium and high But what really matters is which completed First -
	// order will be -> High, Medium, Low (Not always necessarily because its used
	// as a hint to system

	// Yield Example
//		MyThread t1 = new MyThread("t1");
//		MyThread t2 = new MyThread("t2");
//		t1.start();
//		t2.start();
	// When using Thread.yield the result is more scrambled
//	}

	@Override
	public void run() {
		int i = 0;
		while (i++ < 20) {
			try {
				Thread.sleep(100);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			System.out.println("Hello World !!" + " -> " + i);
		}
	}

	public static void main(String[] args) throws InterruptedException {
		MyThread_Functions t1 = new MyThread_Functions("t1");
		t1.setDaemon(true); // Background Thread which gets ignored By JVM
		// so when JVM notices main is completed it also stops daemon which is still
		// running automatically
		// otherwise it will complete the entire thread process
		t1.start();
		Thread.sleep(1000);
		System.out.println("Main Func End");
	}

}
