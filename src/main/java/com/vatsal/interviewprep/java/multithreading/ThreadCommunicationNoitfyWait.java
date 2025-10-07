package com.vatsal.interviewprep.java.multithreading;

class SharedResource {
	private int data;
	private boolean hasData;

	public synchronized void produce(int value) {
		while(hasData) {
			try {
				wait();
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}
		data = value;
		hasData = true;
		System.out.println("Produced: " + value);
		notify(); //notifies thread that is trying to access the same object as the current thread
		//use notify all when multiple number of consumer or producer
		//For multiple consumer - Use Synchronized Block so a single consumer who gets the chance can consume completely
		//after that the next consumer that woke up will go into waiting state because someone already consumed
		//For multiple Provider - Same will happen when consumer notifies all but in case producer notifies and wake another producer up
		//in this case while loop checking for hasData will come into play and producer will now wait knowing someone produced already
		
		//Use While loop and NotifyAll in case of multiple producer and consumer
	}

	public synchronized int consume() {
		while(!hasData) {
			try {
				wait();
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}
		hasData =  false;
		System.out.println("Consumed: "+ data);
		notify();
		return data;
	}
}

class Producer implements Runnable {
	private SharedResource resource;

	public Producer(SharedResource resource) {
		this.resource = resource;
	}

	@Override
	public void run() {
		for (int i = 0; i < 10; i++) {
			resource.produce(i);
		}
	}
}

class Consumer implements Runnable{
	
	private SharedResource resource;
	
	public Consumer(SharedResource resource) {
		this.resource =  resource;
	}
	@Override
	public void run() {
		for(int i=0;i<10;i++) {
			int value = resource.consume();
		}
	}
	
}

public class ThreadCommunicationNoitfyWait {

	public static void main(String[] args) {
		SharedResource resource = new SharedResource();
		Thread producerThread = new Thread(new Producer(resource));
		Thread comsumerThread = new Thread(new Consumer(resource));
		
		producerThread.start();
		comsumerThread.start();
	}

}
