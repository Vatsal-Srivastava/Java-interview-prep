package com.vatsal.interviewprep.java.multithreading.practicetask.AtomicClasses_VolatilevsAtomic_CAS_LockFreeUpdates;

import java.util.concurrent.atomic.AtomicInteger;

class SharedResource {
	private volatile int count = 0;
	private AtomicInteger atomicCount = new AtomicInteger(0);

	public int getCount() {
		return count;
	}

	public void setCount(int count) {
		this.count = count;
	}

	public AtomicInteger getAtomicCount() {
		return atomicCount;
	}

	public void setAtomicCount(AtomicInteger atomicCount) {
		this.atomicCount = atomicCount;
	}

	public void inCount() {
		count++;
	}

	public void inAtomicCount() {

		int updatedValue = atomicCount.incrementAndGet();
	}
}

public class AtomicCounterDemo {
public static void main(String[] args) throws InterruptedException {
	SharedResource s1 = new SharedResource();
	SharedResource s2 = new SharedResource();
	Thread t2 = new Thread(()->{
		for (int i = 0; i < 100; i++) {
			s1.inCount();
			s2.inAtomicCount();
		}
	});
	Thread t3 = new Thread(()->{
		for (int i = 0; i < 100; i++) {
			s1.inCount();
			s2.inAtomicCount();
		}
	});
	Thread t4 = new Thread(()->{
		for (int i = 0; i < 100; i++) {
			s1.inCount();
			s2.inAtomicCount();
		}
	});
	Thread t5 = new Thread(()->{
		for (int i = 0; i < 100; i++) {
			s1.inCount();
			s2.inAtomicCount();
		}
	});
	Thread t6 = new Thread(()->{
		for (int i = 0; i < 100; i++) {
			s1.inCount();
			s2.inAtomicCount();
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
	
	System.out.println("Final Normal Count : "+s1.getCount());
	System.out.println("Final Atomic Count : "+s2.getCount());
}
}
