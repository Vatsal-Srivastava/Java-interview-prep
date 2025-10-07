package com.vatsal.interviewprep.java.streamspractice;

import java.util.function.Predicate;

public class Java8Demo {

	public static void main(String[] args) {
		// Streams

		// Java 8 --> minimal code, functional Programming
		// lambda expression, date and time API, Streams

		// Lambda expression
		// anonymous function with no name no return type no access modifier
		// Thread t1 = new Thread(()-> System.out.println("Hello"));
		
		// List of functional interface -> Runnable, Comparator, Predicate, Function

		//Predicate 
		Predicate<Integer> isEven = x -> x % 2 == 0;
		System.out.println("10 is even ? : " + isEven.test(10));
		
		Predicate<String> isStartingWithA = x -> x.toLowerCase().startsWith("A");
		Predicate<String> isEndingWithT = x -> x.toLowerCase().endsWith("T");
		Predicate<String> and = isStartingWithA.and(isEndingWithT);
		
		System.out.println("Ankit Starts with A ? : " + isStartingWithA.test("Ankit"));
		System.out.println("Ankit ends with t ? : " + isEndingWithT.test("Ankit"));
	}

}
