package com.vatsal.interviewprep.java.multithreading;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLockDemo {
	
	private final Lock lock = new ReentrantLock();
	//
	
	public void outerMethod() {
		lock.lock();
//		lock.lockInterruptibly();
		try {
			System.out.println("Outer Method");
			innerMethod();
		} finally {
			lock.unlock();
		}
	}

	private void innerMethod() {
		lock.lock();
		try {
			System.out.println("Inner Method");
		} finally {
			lock.unlock();
		}
		
	}

	public static void main(String[] args) {
		ReentrantLockDemo demo = new ReentrantLockDemo();
		demo.outerMethod();
	}

}
