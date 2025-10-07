package com.vatsal.interviewprep.java.multithreading;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BankAccount_ReentrantLock {
	private int balance = 1000;

	private final Lock lock = new ReentrantLock();

//	public synchronized void withdraw(int amount) throws InterruptedException {
//		System.out.println(Thread.currentThread().getName() + " attempting to withdraw " + amount);
//		if (balance >= amount) {
//			System.out.println(Thread.currentThread().getName() + " proceeding with withdrawal");
	// Stimulate time taken to process the transaction
//			Thread.sleep(3000); // What if this operation time is longer since synchronized keyword is used next
//								// Thread can only access this if current thread is completed
//			balance -= amount;
//			System.out
//					.println(Thread.currentThread().getName() + " completed Withdrawal. Remaining Balance: " + balance);
//		} else {
//			System.out.println(Thread.currentThread().getName() + " insufficient balance");
//		}
//	}

	// So we use lock interface

	public void withdraw(int amount) {
		System.out.println(Thread.currentThread().getName() + " attempting to withdraw " + amount);

		try {
//			lock.tryLock(); //simple with not time 
			if (lock.tryLock(1000, TimeUnit.MILLISECONDS)) {
				if (balance >= amount) {
					try {
						System.out.println(Thread.currentThread().getName() + " proceeding with withdrawal");
						Thread.sleep(3000); // Stimulate time taken to process the transaction
						balance -= amount;
						System.out.println(Thread.currentThread().getName()
								+ " completed Withdrawal. Remaining Balance: " + balance);
					} catch (Exception e) {
						System.out.println(Thread.currentThread().getName() + " Withdrawal Process Interrupted");
						Thread.currentThread().interrupt();
					} finally {
						lock.unlock();
					}
				} else {
					System.out.println(Thread.currentThread().getName() + " insufficient balance");
				}
			} else {
				System.out.println(Thread.currentThread().getName() + " could not acquire the lock, will try later !!");
			}
		} catch (Exception e) {
			Thread.currentThread().interrupt();
		}

	}

	// IMPROVED VERSION WITH RETRIES
	public void withdraw(int amount, int maxRetries, long retryDelayMillis) {
		System.out.println(Thread.currentThread().getName() + " attempting to withdraw " + amount);

		int attempts = 0;
		boolean success = false;

		while (attempts < maxRetries && !success) {
			if (attempts > 0) {
				System.out
						.println(Thread.currentThread().getName() + " tried to get the lock " + attempts + " time(s)");
			}
			try {
				if (lock.tryLock(1000, TimeUnit.MILLISECONDS)) { // wait up to 1s each attempt
					try {
						if (balance >= amount) {
							System.out.println(Thread.currentThread().getName() + " proceeding with withdrawal");
							Thread.sleep(3000); // simulate processing
							balance -= amount;
							System.out.println(Thread.currentThread().getName()
									+ " completed Withdrawal. Remaining Balance: " + balance);
						} else {
							System.out.println(Thread.currentThread().getName() + " insufficient balance");
						}
						success = true;
					} // lock acquired and operation attempted
					catch (Exception e) {
						System.out.println(Thread.currentThread().getName() + " Withdrawal Process Interrupted");
						Thread.currentThread().interrupt();
// interrupt is important only logging it is ignoring the thread  
					} finally {
						lock.unlock();
					}
				} else {
					attempts++;
					if (attempts < maxRetries) {
						System.out.println(Thread.currentThread().getName() + " could not acquire lock, retrying in "
								+ retryDelayMillis + " ms...");
						Thread.sleep(retryDelayMillis);
					} else {
						System.out
								.println(Thread.currentThread().getName() + " gave up after " + attempts + " attempts");
					}
				}
			} catch (Exception e) {
				e.printStackTrace();
				Thread.currentThread().interrupt();
				//Manually restores interrupt flag to TRUE because it was made false by the Exception catching above 
				//We need it to be in interrupted state even though we caught it already 
				//So that our parent code can see this thread was interrupted
				//So its a good practice
			}
		}
		
		//Cleanup code 
		if(Thread.currentThread().isInterrupted()) {
			System.out.println("Cleanup Time");
		}
	}
	
	

}
