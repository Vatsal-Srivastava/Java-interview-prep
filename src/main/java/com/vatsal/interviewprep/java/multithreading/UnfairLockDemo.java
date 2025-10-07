package com.vatsal.interviewprep.java.multithreading;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class UnfairLockDemo {
	private final Lock unfairLock = new ReentrantLock();
//	By default, ReentrantLock is unfair → it doesn’t guarantee first-come-first-served order for threads waiting on the lock.
//
//	If multiple threads are waiting, the lock may pick whichever thread the scheduler wakes up first (not necessarily the one that waited longest
	private final Lock fairLock = new ReentrantLock(true); //FIFO
	
	public void accessResource() {
//		unfairLock.lock();
		fairLock.lock();
		try {
			System.out.println(Thread.currentThread().getName()+ " acquired the lock.");
			Thread.sleep(1000);
		} catch (Exception e) {
			Thread.currentThread().interrupt();
		} finally {
//			unfairLock.unlock();
			fairLock.unlock();
			System.out.println(Thread.currentThread().getName()+ " released the lock.");
		}
	}
	public static void main(String[] args) {
		UnfairLockDemo ex = new UnfairLockDemo();
		Runnable task = () -> {
			ex.accessResource();
		};
		
		Thread thread1 = new Thread(task, "Thread 1");
		Thread thread2 = new Thread(task, "Thread 2");
		Thread thread3 = new Thread(task, "Thread 3");
		
		thread1.start();
		thread2.start();
		thread3.start();
//		In Java, System.out.println is not synchronized with lock acquisition.
//
//		The moment Thread 2 acquires the lock (after Thread 1 unlocks), it can print before Thread 1’s “released” message is flushed to the console.
//
//		So the logs interleave, giving an illusion that fairness is broken.
//
//		It’s just a print-ordering artifact, not incorrect locking.
	}

}
