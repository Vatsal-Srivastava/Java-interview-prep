package com.vatsal.interviewprep.java.streamspractice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class LazyEvaluationDemo {

	public static void main(String[] args) {
		List<String> names = Arrays.asList("Anna", "Bob", "Charlie", "David");
		Stream<String> stream = names.stream().filter(name->{
			System.out.println("Filtering: "+name); //Will Print Bob too 
			return name.length()>3;
		} );
		System.out.println("Before terminal Operation");
		List<String> result = stream.collect(Collectors.toList()); //only after terminal Operation will it filter demonstrating laziness
		
		System.out.println("After terminal Operation");
		System.out.println(result);
	}

}
