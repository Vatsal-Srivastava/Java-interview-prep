package com.vatsal.interviewprep.java.multithreading;

public class Counter_SynchronizedKeyword {

	private int count = 0;

	public synchronized void increment() {
		count++;
	}

//	public void increment() {
//		synchronized(this) {
//			count++;
//		}
//		
//	}
//	this keyword inside synchronized block parameter is because two threads a using one single object in the example

	public int getCount() {
		return count;
	}
	// Before Synchronized value may different from 2000 because both thread might
	// read same instance like 101 both tries to increment and final value is 102 to
	// its skips
	// After synchronized keyword it wont happen you will always get 2000
}
