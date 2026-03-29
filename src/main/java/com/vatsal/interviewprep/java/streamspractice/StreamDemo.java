package com.vatsal.interviewprep.java.streamspractice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamDemo {

	private static Stream<Integer> stream;

	public static void main(String[] args) {
		// Feature introduced in Java 8
		// Process collections of data in a functional and declarative manner
		// Simplify Data Processing
		// Embraces Functional Programming
		// Improve Readability And Maintainability
		// Enable Easy Parallelism

		// What is stream?
		// A sequence of elements supporting functional and declarative programming

		// How to use Streams ?
		// Source, intermediate, operations and terminal operations
		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

		// Count even numbers
		// int count =0;
		// for(int i: numbers) {
		// if(i%2==0) {
		// count++;
		// }
		// }
		// System.out.println(count);

		// Using Stream
		System.out.println(numbers.stream().filter(x -> x % 2 == 0).count());

		// Stream Creation
		// 1. From collections
		List<Integer> num = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
		Stream<Integer> stream2 = num.stream();
		
		// 2. From Arrays
		String[] arr = { "a", "b", "c" };
		Stream<String> stream3 = Arrays.stream(arr);
		
		// 3. Using Stream.of()
		Stream<String> stream = Stream.of("a", "b", "c");
		
		// 4. Infinite Stream
		Stream<Integer> generate = Stream.generate(() -> 1);
		Stream<Integer> iterate = Stream.iterate(1, x -> x + 1);
		
		List<Integer> iterateList = Stream.iterate(1, x -> x + 1).limit(100).collect(Collectors.toList());
	}

}
