package com.vatsal.interviewprep.java.multithreading.practicetask;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

class SharedResource3 {
	int[] buffer;
	int head = 0, tail=0 , count=0, capacity;
	ReentrantLock lock = new ReentrantLock();
	Condition notFull = lock.newCondition();
	Condition notEmpty = lock.newCondition();
	
	public SharedResource3(int capacity) {
		this.capacity = capacity;
		this.buffer = new int[capacity];
		this.tail = capacity-1;
	}
	
	public void put(int item) {
		lock.lock();
		if(count == capacity) {
			try {
				notFull.await();
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				e.printStackTrace();
			}
		}
		this.buffer[tail] = item;
		tail = (tail + 1) % capacity;
		count++;
		notEmpty.signal(); // notify consumers
		lock.unlock();
		System.out.println(Thread.currentThread().getName()+" produced item :" +item);
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			e.printStackTrace();
		}
	}
	
	public int take() {
		lock.lock();
		if(head == 0) {
			try {
				notEmpty.await();
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				e.printStackTrace();
			}
		}
		int item = buffer[head];
		System.out.println(Thread.currentThread().getName()+" consumed item :" +item);
		head = (head + 1) % capacity;
		count--;
		try {
			Thread.sleep(100);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			e.printStackTrace();
		}
		notFull.signal(); // notify producers
		lock.unlock();
		return item;
	}
}
public class BoundedBufferWithLock {

	public static void main(String[] args) {
		SharedResource3 buffer = new SharedResource3(5);
		Thread producer1 = new Thread(()->{
			for (int i = 0; i < 5; i++) {
				buffer.put(i);
			}
		},"Producer 1");
		Thread producer2 = new Thread(()->{
			for (int i = 0; i < 5; i++) {
				buffer.put(i);
			}
		},"Producer 2");
		Thread consumer1 = new Thread(()-> {
			while(true) {
				
			}
		});
	}

}
