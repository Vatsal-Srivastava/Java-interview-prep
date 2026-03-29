package com.vatsal.interviewprep.java.multithreading.practicetask.SynchronizationIntrinsicLocks;

class BankAccount {
	private int balance;

	public BankAccount(int initial) {
		this.balance = initial;
	}

	public int getBalance() {
		return balance;
	}

	public void setBalance(int balance) {
		this.balance = balance;
	}

	public void deposit(int amount) {
		balance += amount;
	}

	public synchronized void depositWithSync(int amount) {
		balance += amount;
	}
}

public class AccountSyncDemo {
	public static void main(String[] args) throws InterruptedException {
		BankAccount ba = new BankAccount(0);

		Thread t1 = new Thread(() -> {
			for (int i = 0; i < 100; i++) {
				ba.deposit(1000);
			}
		});
		Thread t2 = new Thread(() -> {
			for (int i = 0; i < 100; i++) {
				ba.deposit(1000);
			}
		});
		Thread t3 = new Thread(() -> {
			for (int i = 0; i < 100; i++) {
				ba.deposit(1000);
			}
		});
		Thread t4 = new Thread(() -> {
			for (int i = 0; i < 100; i++) {
				ba.deposit(1000);
			}
		});
		Thread t5 = new Thread(() -> {
			for (int i = 0; i < 100; i++) {
				ba.deposit(1000);
			}
		});

		t1.start();
		t2.start();
		t3.start();
		t4.start();
		t5.start();

		t1.join();
		t2.join();
		t3.join();
		t4.join();
		t5.join();

		System.out.println("Final balance without Sync : " + ba.getBalance());

		BankAccount baSync = new BankAccount(0);

		Thread t6 = new Thread(() -> {
			for (int i = 0; i < 100; i++) {
				baSync.depositWithSync(1000);
			}
		});
		Thread t7 = new Thread(() -> {
			for (int i = 0; i < 100; i++) {
				baSync.depositWithSync(1000);
			}
		});
		Thread t8 = new Thread(() -> {
			for (int i = 0; i < 100; i++) {
				baSync.depositWithSync(1000);
			}
		});
		Thread t9 = new Thread(() -> {
			for (int i = 0; i < 100; i++) {
				baSync.depositWithSync(1000);
			}
		});
		Thread t10 = new Thread(() -> {
			for (int i = 0; i < 100; i++) {
				baSync.depositWithSync(1000);
			}
		});

		t6.start();
		t7.start();
		t8.start();
		t9.start();
		t10.start();

		t6.join();
		t7.join();
		t8.join();
		t9.join();
		t10.join();

		System.out.println("Final balance with Sync : " + baSync.getBalance());
	}
}
