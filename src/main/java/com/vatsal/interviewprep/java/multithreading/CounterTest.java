package com.vatsal.interviewprep.java.multithreading;

public class CounterTest {

	public static void main(String[] args) {
		Counter_SynchronizedKeyword counter = new Counter_SynchronizedKeyword();
		MyThread2 t1 = new MyThread2(counter);
		MyThread2 t2 = new MyThread2(counter);
		t1.start();
		t2.start();
		try {
			t1.join();
			t2.join();
		} catch (Exception e) {
			// TODO: handle exception
		}
		System.out.println(counter.getCount());
	}

}

class MyThread2 extends Thread {
	private Counter_SynchronizedKeyword counter;

	MyThread2(Counter_SynchronizedKeyword counter) {
		this.counter = counter;
	}

	@Override
	public void run() {
		for (int i = 0; i < 1000; i++) {
			counter.increment();
		}
	}

}