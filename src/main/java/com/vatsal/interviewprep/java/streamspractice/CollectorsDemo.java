package com.vatsal.interviewprep.java.streamspractice;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CollectorsDemo {

	public static void main(String[] args) {
		// 1.
		List<String> names = Arrays.asList("Vatsal", "Nishad", "Ankit", "Mohit", "Aman", "Ankita");
		List<String> filterNames = names.stream().filter(x -> x.toLowerCase().startsWith("a"))
				.collect(Collectors.toList());
		System.out.println(filterNames);

		List<Integer> nums = Arrays.asList(1, 1, 1, 2, 2, 3, 3, 4, 5, 4, 5);
		System.out.println(nums.stream().collect(Collectors.toSet()));

		// 2. Collection to specific collections
		names.stream().collect(Collectors.toCollection(() -> new ArrayDeque<>()));

		// 3. Joining Strings
		// Concatenate stream elements into a single stream
		System.out.println(names.stream().map(String::toUpperCase).collect(Collectors.joining(", ")));

		// 4. Summarizing Data
		// Generates statistical summary (count, sum, min, average, max)
		List<Integer> numbs = Arrays.asList(2, 3, 5, 7, 11);
		IntSummaryStatistics stats = numbs.stream().collect(Collectors.summarizingInt(x -> x));
		System.out.println("Count :" + stats.getCount());
		System.out.println("Sum :" + stats.getSum());
		System.out.println("Max :" + stats.getMax());
		System.out.println("Min :" + stats.getMin());
		System.out.println("Average :" + stats.getAverage());

		// 5. Individual summarizing functions
		// Works for all above function
		List<Integer> numbes = Arrays.asList(2, 3, 5, 7, 11);
		Double average = numbes.stream().collect(Collectors.averagingInt(x -> x));

		// 6. Grouping Elements
		List<String> words = Arrays.asList("Hello", "world", "java", "streams", "collecting");
		// simple grouping
		System.out.println(words.stream().collect(Collectors.groupingBy(String::length)));
		// First group then do something
		System.out.println(words.stream().collect(Collectors.groupingBy(String::length, Collectors.joining(", "))));
		System.out.println(words.stream().collect(Collectors.groupingBy(String::length, Collectors.counting())));
		//
		System.out.println(words.stream().collect(
				Collectors.groupingBy(String::length, () -> new TreeMap<Integer, Long>(), Collectors.counting())));

		// 7.Partitioning Elements
		// Partitions elements into two groups (true and false)based on predicate
		System.out.println(words.stream().collect(Collectors.partitioningBy(x -> x.length() > 5)));

		// Mapping and Collecting
		// Applies a mapping function before collecting
		words.stream().collect(Collectors.mapping(String::toUpperCase, Collectors.toList()));

		// Counting Word occurrences
		String sentence = "hello world hello java world";
		System.out.println(
				Arrays.stream(sentence.split(" ")).collect(Collectors.groupingBy(x -> x, Collectors.counting())));

		// Partitioning even and odd number
		List<Integer> l1 = Arrays.asList(1, 2, 3, 4, 5, 6);

		System.out.println(l1.stream().collect(Collectors.partitioningBy(x -> x % 2 == 0)));

		// Summing Values in map
		Map<String, Integer> items = new HashMap<>();
		items.put("Apple", 10);
		items.put("Banana", 20);
		items.put("Orange", 15);
		System.out.println(items.values().stream().reduce(Integer::sum));
		System.out.println(items.values().stream().collect(Collectors.summingInt(x -> x)));

		// Creating a Map from Stream Elements
		List<String> fruits = Arrays.asList("Apple", "Banana", "Cherry");
		System.out.println(fruits.stream().collect(Collectors.toMap(String::toUpperCase, String::length)));

		// Words occurrence using toMap
		List<String> fruits2 = Arrays.asList("Apple", "Banana", "Orange", "Apple", "Banana", "Apple");
		System.out.println(fruits2.stream().collect(Collectors.toMap(k -> k, v -> 1, (x, y) -> x + y)));
	}
}
