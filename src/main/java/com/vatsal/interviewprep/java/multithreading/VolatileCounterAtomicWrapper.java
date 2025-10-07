package com.vatsal.interviewprep.java.multithreading;

import java.util.concurrent.atomic.AtomicInteger;

class Counter {
//    private volatile int count = 0; synchronized or lock can be used but there is AtomicInteger
	
    private AtomicInteger count = new AtomicInteger(0);

    public int getCount() {
        return count.get();
    }

    public void increment() {
//        count++;
    	count.incrementAndGet();
    }
}

class WriterThread implements Runnable {
    private final Counter counter;

    WriterThread(Counter counter) {
        this.counter = counter;
    }

    @Override
    public void run() {
        for (int i = 0; i < 1000; i++) {
            counter.increment();
        }
    }
}

class ReaderThread implements Runnable {
    private final Counter counter;

    ReaderThread(Counter counter) {
        this.counter = counter;
    }

    @Override
    public void run() {
        System.out.println("Final Count: " + counter.getCount());
    }
}

public class VolatileCounterAtomicWrapper {
    public static void main(String[] args) throws InterruptedException {
        Counter counter = new Counter();

        Thread t1 = new Thread(new WriterThread(counter));
        Thread t2 = new Thread(new WriterThread(counter));

        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println(counter.getCount());
    }
}
