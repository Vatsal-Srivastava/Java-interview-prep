package com.vatsal.interviewprep.java.multithreading.practicetask.ThreadBasicsLifecycle;


class TransactionTask implements Runnable {

	@Override
	public void run() {
		System.out.println(Thread.currentThread().getName());
		try {
			Thread.sleep(2000);
			System.out.println("Transaction Completed By "+ Thread.currentThread().getName());
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			e.printStackTrace();
		}
	}

}

public class TransactionSimulation {
	public static void main(String[] args) throws InterruptedException {
		TransactionTask transaction = new TransactionTask();
		Thread t1 = new Thread(transaction);
		Thread t2 = new Thread(transaction);
		Thread t3 = new Thread(transaction);
		System.out.println(t1.getState());
		t1.start();
		System.out.println(t2.getState());
		t2.start();
		System.out.println(t3.getState());
		t3.run();
		System.out.println("All transaction Completed");
		
		t1.join();
		t2.join();
		t3.join();
		
		System.out.println(t1.getState());
		System.out.println(t2.getState());
		System.out.println(t3.getState());
		
	}
}
