package com.vatsal.interviewprep.java.streamspractice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;
import java.util.stream.Collectors;

public class Java8Demo {

	public static void main(String[] args) {
		// Streams

		// Java 8 --> minimal code, functional Programming
		// lambda expression, date and time API, Streams

		// Lambda expression
		// anonymous function with no name no return type no access modifier
		// Thread t1 = new Thread(()-> System.out.println("Hello"));

		// List of functional interface -> Runnable, Comparator, Predicate, Function,
		// Consumer

		// Predicate : Tests a condition and returns true or false (boolean result)
		// Abstract method: boolean test(T t);
		Predicate<Integer> isEven = x -> x % 2 == 0;
		System.out.println("10 is even ? : " + isEven.test(10));

		Predicate<String> isStartingWithA = x -> x.toLowerCase().startsWith("A");
		Predicate<String> isEndingWithT = x -> x.toLowerCase().endsWith("T");
		Predicate<String> and = isStartingWithA.and(isEndingWithT);
		// Predicate<String> or = isStartingWithA.or(isEndingWithT);

		System.out.println("Ankit Starts with A ? : " + isStartingWithA.test("Ankit"));
		System.out.println("Ankit ends with t ? : " + isEndingWithT.test("Ankit"));

		// Function : Takes an input and returns some output (can be any type).
		// Abstract method: R apply(T t);
		Function<Integer, Integer> doubleIt = x -> 2 * x;
		Function<Integer, Integer> trippleIt = x -> 3 * x;
		// andThen() --> return new functional interface
		System.out.println("First double 2 then tripple it: " + doubleIt.andThen(trippleIt).apply(2));
		// compose() same as andThen() executes the parameter function first(reverse
		// order of andThen())
		System.out
				.println("Tripple it 2 first then double it using compose(): " + doubleIt.compose(trippleIt).apply(2));
		System.out.println("Double of 4 is: " + doubleIt.apply(4));

		// Function.identity() -> will use later
		Function<Integer, Integer> identity = Function.identity();
		System.out.println("Returns Same Value as input : " + identity.apply(5));

		Consumer<Integer> consume = x -> System.out.println("Consumer consumed : " + x);
		consume.accept(5);

		List<Integer> list = Arrays.asList(1, 2, 3, 4);
		Consumer<List<Integer>> printList = x -> {
			for (int i : x) {
				System.out.println(i);
			}
		};
		printList.accept(list);

		// Supplier
		Supplier<String> giveHelloWorld = () -> "Hello World";
		giveHelloWorld.get();

		// Combined Example
		Predicate<Integer> predicate = x -> x % 2 == 0; // return boolean
		
		Function<Integer, Integer> function = x -> x * x; // return calculated value
		
		Consumer<Integer> consumer = x -> System.out.println(x); // takes an input and returns nothing
		
		Supplier<Integer> supplier = () -> 100; // Represents a supplier of results that takes no input
		
		Supplier<List<String>> defaultList = () -> new ArrayList<>();
		List<String> list1 = defaultList.get(); // fresh list
		List<String> list2 = defaultList.get(); // another fresh list
		
		// No Object creation again and again when used supplier
		System.out.println("Combined Example....");
		if (predicate.test(supplier.get())) {
			consumer.accept(function.apply(supplier.get()));
		}

		// BiPredicate, BiConsumer, BiFunction -. They take 2
		BiPredicate<Integer, Integer> bipredicate = (x, y) -> (x + y) % 2 == 0;
		BiFunction<String, String, Integer> bifunction = (x, y) -> (x + y).length();
		BiConsumer<Integer, String> biconsumer = (x, y) -> {
			System.out.println(x);
			System.out.println(y);
		};

		// Function<Integer, Integer> a = x -> x * x;
		// BiFunction<String, String, Integer> b = (x, y) -> (x + y).length();
		// Avoid above line by using UnaryOperator
		UnaryOperator<Integer> a = x -> 2 * x;
		BinaryOperator<Integer> b = (x, y) -> x + y;
		
		
		// Method Reference --> use method without invoking & in place of lambda expression
		List<String> students = Arrays.asList("Ram", "Shyam", "Ghanshyam");
        //students.forEach(x -> System.out.println(x));
		students.forEach(System.out::println); //Passing method as a parameter using method reference
		
		
		// Constructor Reference
		List<String> names = Arrays.asList("A","B","C");
        //List<MobilePhone> mobilePhoneList = names.stream().map(x -> new MobilePhone(x)).collect(Collectors.toList());
		List<MobilePhone> mobilePhoneList = names.stream().map(MobilePhone::new).collect(Collectors.toList());

		
		// Notes
		// System.out.println("Hello") → “Do it now!”

		// System.out::println → “Here’s a recipe for printing, use it whenever you
		// need.”

	}
}

class MobilePhone{
	String name;
	public MobilePhone(String name) {
		this.name = name;
	}
}
