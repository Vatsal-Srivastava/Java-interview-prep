package com.vatsal.interviewprep.java.multithreading.executorframework;

import java.util.concurrent.CyclicBarrier;

public class CyclicBarrierRealLifeEx {

	public static void main(String[] args) {
		int numberOfSubsystems = 4;
		CyclicBarrier barrier = new CyclicBarrier(numberOfSubsystems, new Runnable() {

			@Override
			public void run() {
				System.out.println("All Subsytems are up and running. System startup complete.");
			}
		});

		Thread webServerThread = new Thread(new Subsystem("Web Server", 2000, barrier));
		Thread databaseThread = new Thread(new Subsystem("Database", 2000, barrier));
		Thread cacheThread = new Thread(new Subsystem("Cache", 2000, barrier));
		Thread messagingServiceThread = new Thread(new Subsystem("Messaging queue", 2000, barrier));

		webServerThread.start();
		databaseThread.start();
		cacheThread.start();
		messagingServiceThread.start();
	}

}

class Subsystem implements Runnable {

	private String name;
	private CyclicBarrier barrier;
	private int initializationTime;

	Subsystem(String name, int initializationTime, CyclicBarrier barrier) {
		this.name = name;
		this.initializationTime = initializationTime;
		this.barrier = barrier;
	}

	@Override
	public void run() {
		try {
			System.out.println(name + " initialization started.");
			Thread.sleep(initializationTime);
			System.out.println(name + " initialization complete");
			barrier.await();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
