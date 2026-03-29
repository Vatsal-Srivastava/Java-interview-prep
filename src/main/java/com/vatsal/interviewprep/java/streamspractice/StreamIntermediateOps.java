package com.vatsal.interviewprep.java.streamspractice;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamIntermediateOps {

	public static void main(String[] args) {
		// Intermediate operations transform a stream into another stream
		// They are lazy, meaning they don't execute until a terminal operation(collect,
		// count, etc) is invoked

		// 1. Filter -> Takes predicate as an input does not return it but acts like a
		// sieve. Does'nt transform element
		List<String> names = Arrays.asList("Vatsal", "Nishad", "Ankit", "Mohit", "Aman", "Ankit");
		Stream<String> filterNames = names.stream().filter(x -> x.toLowerCase().startsWith("a"));
		// No filtering done at this point
		System.out.println(filterNames.count());
		// Terminal operation count() called, now the filter will work

		// 2. Map -> Takes Function as a input, Used for performing operation on data
		// and return it
		Stream<String> upperNames = names.stream().map(String::toUpperCase);

		// 3. Sorted List
		System.out.println("Sorted Example ...");
		Stream<String> sortedNames = names.stream().sorted(new Comparator<String>() {
			@Override
			public int compare(String o1, String o2) {
				return o1.length() - o2.length();
			}
		});

		// 4.Unique
		System.out.println("Unique Example ...");
		long count = names.stream().filter(x -> x.startsWith("A")).distinct().count();

		// 5. Limit
		System.out.println("Limit Example ...");
		System.out.println(Stream.iterate(1, x -> x + 1).limit(100).count());

		// 6. Skip
		System.out.println("Skip Example ...");
		System.out.println(Stream.iterate(1, x -> x + 1).skip(10).limit(100).peek(System.out::println).count());

		// 7. Peek
		// Perform an action on each element as it it consumed
		// Same as forEach but does not terminate
		System.out.println("Peek Example ...");
		Stream.iterate(1, x -> x + 1).skip(10).limit(100).peek(System.out::println).count();

		// 8. flatMap
		// Handles streams of collections, lists, or arrays, where each element is
		// itself a collection
		// Flatten nested structures (e.g. lists within lists) so that they can process
		// as a single sequence of elements
		// Transform and flatten elements at the same time.
		List<List<String>> listOfList = Arrays.asList(Arrays.asList("apple", "banana"), Arrays.asList("orange", "kiwi"),
				Arrays.asList("pear", "grape"));
		System.out.println(listOfList.get(1).get(1));
		System.out.println(listOfList.stream().flatMap(x -> x.stream()).map(String::toUpperCase).toList());
		
		List<String> sentences = Arrays.asList("Hello World", "Java streams are powerful","flatMap is useful");
		
		System.out.println(sentences.stream().flatMap(x->Arrays.stream(x.split(" "))).map( String::toUpperCase).toList());
	}
}
