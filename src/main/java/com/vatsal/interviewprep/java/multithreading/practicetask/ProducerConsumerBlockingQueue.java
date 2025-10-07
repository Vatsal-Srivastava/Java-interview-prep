package com.vatsal.interviewprep.java.multithreading.practicetask;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

class LogQueue{
	BlockingQueue<String> logQueue = new ArrayBlockingQueue<>(10);
	
	//Synchronized not required BlockingQueue handles it
	void produce(String item) {
		try {
			System.out.println(Thread.currentThread().getName()+" produced item : "+item);
			logQueue.put(item); //If you want to wait for queue to be empty used for bounded queue
//			logQueue.add(item); //if not bounded size to 10
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			e.printStackTrace();
		}
	}
	
	String consume() {
			try {
				String item =  logQueue.take();
				System.out.println(Thread.currentThread().getName()+" consumed item : "+ item);
				Thread.sleep(500);
				return item;
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				e.printStackTrace();
			}
		
		return "Log Processing Queue empty !!";
	}
}


public class ProducerConsumerBlockingQueue {

	public static void main(String[] args) throws InterruptedException {
		LogQueue processLog = new LogQueue();
		
		Thread[] producerThreads =  new Thread[3];
		Thread[] consumerThreads =  new Thread[2];
		
		System.out.println("Log Processsing Started");
		for (int i = 0; i < 3; i++) {
			producerThreads[i] = new Thread(()->{
				for (int j = 0; j < 5; j++) {
					processLog.produce(String.valueOf(j));
				}
			},"Producer "+i);
			producerThreads[i].start();
		}
		
		for (int i = 0; i < 2; i++) {
			int cnum = i;
			consumerThreads[i] = new Thread(()->{
				while(true) {
					String item = processLog.consume();
					if("POISON".equals(item)) {
						System.out.println("Consumer " + cnum +" Exited");
						break;
					}
				}
			},"Consumer "+i);
			consumerThreads[i].start();
		}

		
		for(Thread pro : producerThreads) {
			pro.join();
		}
		for (int i = 0; i < 2; i++) {
	        processLog.produce("POISON");
	    }
		for(Thread con : consumerThreads) {
			con.join();
		}
		System.out.println("Log Processsing Ended");
	}

}
