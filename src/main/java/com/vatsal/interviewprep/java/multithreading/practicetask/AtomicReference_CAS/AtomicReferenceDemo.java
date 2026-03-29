package com.vatsal.interviewprep.java.multithreading.practicetask.AtomicReference_CAS;

import java.util.concurrent.atomic.AtomicReference;

class Price {
	private int amount;

	public Price(int amount) {
		this.amount = amount;
	}

	public int getAmount() {
		return amount;
	}

	public void setAmount(int amount) {
		this.amount = amount;
	}
}

public class AtomicReferenceDemo {
	public static void main(String[] args) throws InterruptedException {
		AtomicReference<Price> ref = new AtomicReference<>(new Price(100));
		
		Thread t1 = new Thread(() -> {
            Price oldVal, newVal;
            do {
                oldVal = ref.get();
                newVal = new Price(oldVal.getAmount() + 50);
            } while (!ref.compareAndSet(oldVal, newVal));
            System.out.println("T1 Updated: " + ref.get().getAmount());
        });
		
		Thread t2 = new Thread(()-> {
			Price oldVal, newVal;
            do {
                oldVal = ref.get();
                newVal = new Price(oldVal.getAmount() + 100);
            } while (!ref.compareAndSet(oldVal, newVal));
            System.out.println("T2 Updated: " + ref.get().getAmount());
		});
		
		t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final Price: " + ref.get().getAmount());
	}
}
