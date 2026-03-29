package com.vatsal.interviewprep.java.streamspractice;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TerminalOps {

	public static void main(String[] args) {
		List<Integer> num = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

		// 1. Collect
		num.stream().skip(1).collect(Collectors.toList());
		num.stream().skip(1).toList();

		// 2. For Each
		num.stream().forEach(x -> System.out.println(x));

		// Optional<Integer> reducedResult = num.stream().reduce((x,y)-> x+y);
		// 3. Reduce : Combines elements to produce a single result
		// Optional<Integer> reducedResult = num.stream().reduce(Integer::sum);
		Optional<Integer> reducedResult = num.stream().reduce((x, y) -> x + y);
		System.out.println("Reduced result: " + reducedResult.get());

		// 4. Count

		// 5. anyMatch, allMatch, noneMatch return boolean values
		boolean b = num.stream().anyMatch(x -> x % 2 == 0);
		boolean c = num.stream().allMatch(x -> x > 0);
		boolean d = num.stream().noneMatch(x -> x > 0);
		System.out.println(b + " " + c + " " + d);

		// 6. findFirst, FindAny
		System.out.println(num.stream().findFirst().get());
		System.out.println(num.stream().findAny().get());

		// 7. toArray()
		Object[] array = Stream.of(1, 2, 3).toArray();

		// 8. min / max
		System.out.println("Max is: " + Stream.of(2, 44, 69).max(Comparator.naturalOrder()).get());
		// System.out.println("Max is: " + Stream.of(2, 44, 69).max((o1, o2) -> o2 -
		// o1).get());
		System.out.println("Max is: " + Stream.of(2, 44, 69).min(Comparator.naturalOrder()).get());
		
		//9. forEachOrdered -> for parallel stream
		List<Integer> numbs = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
		System.out.println("Using forEach with parallel stream -> 'No Order' ");
		numbs.parallelStream().forEach(System.out::println);
		System.out.println("Using forEachOrdered with parallel stream -> 'Ordered' ");
		numbs.parallelStream().forEachOrdered(System.out::println);

		// Examples
		// Filtering and collecting names
		List<String> names = Arrays.asList("Anna", "Bob", "Charlie", "David");
		System.out.println(names.stream().filter(x -> x.length() > 3).toList());

		// Squaring and sorting numbers
		List<Integer> numbers1 = Arrays.asList(5, 2, 9, 1, 6);
		System.out.println(numbers1.stream().map(x -> x * x).sorted().toList());

		// Summing Values
		List<Integer> numbers2 = Arrays.asList(1, 2, 3, 4, 5);
		System.out.println(numbers2.stream().reduce((x, y) -> x + y).get());

		// Counting Occurrences of character
		String sentence = "Hello World Hello";
		long count = sentence.chars().filter(x -> x == 'l').count();
		System.out.println(count);

		// Stateful(sorted) & stateless(map)

		// Stream cannot be reused after a terminal operation has been called
		Stream<String> stream = names.stream();
		stream.forEach(System.out::println); // terminal operation
		List<String> list = stream.map(String::toUpperCase).toList();
		// Error -> stream has already been operated upon or closed
	}
}
