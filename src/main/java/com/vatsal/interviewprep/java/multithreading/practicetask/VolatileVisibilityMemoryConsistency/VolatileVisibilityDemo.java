package com.vatsal.interviewprep.java.multithreading.practicetask.VolatileVisibilityMemoryConsistency;

import java.util.Iterator;

class FlagWorker {
//	private volatile boolean flag = true; //uncomment to stop loop
	private boolean flag = true;
	
	private int counter = 0;
	
	public void runLoop() {
		while(flag) {
//			System.out.println("Loop Running!!");
		}
	}

	public boolean isFlag() {
		return flag;
	}

	public void setFlag(boolean flag) {
		this.flag = flag;
	}
	
	public void increment() {
		counter++;
	}

	public int getCounter() {
		return counter;
	}

	public void setCounter(int counter) {
		this.counter = counter;
	}	
}
public class VolatileVisibilityDemo {
	public static void main(String[] args) throws InterruptedException {
		FlagWorker fw = new FlagWorker();
		Thread t1 = new Thread(()->{
			fw.runLoop();
		});
		t1.start();
		Thread.sleep(1000);
		fw.setFlag(false);
		
		FlagWorker fw2 = new FlagWorker();
		Thread t2 = new Thread(()->{
			for (int i = 0; i < 100; i++) {
				fw2.increment();
			}
		});
		Thread t3 = new Thread(()->{
			for (int i = 0; i < 100; i++) {
				fw2.increment();
			}
		});
		Thread t4 = new Thread(()->{
			for (int i = 0; i < 100; i++) {
				fw2.increment();
			}
		});
		Thread t5 = new Thread(()->{
			for (int i = 0; i < 100; i++) {
				fw2.increment();
			}
		});
		Thread t6 = new Thread(()->{
			for (int i = 0; i < 100; i++) {
				fw2.increment();
			}
		});
		
		t2.start();
		t3.start();
		t4.start();
		t5.start();
		t6.start();
		
		t2.join();
		t3.join();
		t4.join();
		t5.join();
		t6.join();
		
		System.out.println("Final Counter : "+fw2.getCounter());
	}
}
