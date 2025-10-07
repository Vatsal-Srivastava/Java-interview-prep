package com.vatsal.interviewprep.java.collectionspractice;

import java.util.Stack;

public class StackDemo {

	public static void main(String[] args) {
		//LIFO - Last In First Out
		Stack<Integer> s = new Stack<Integer>();
		s.push(1);
		s.push(2);
		s.push(3);
		s.push(4);
		s.push(5);
		System.out.println(s.pop());
		System.out.println(s.peek());
		System.out.println(s.isEmpty());
		System.out.println(s.size());
		System.out.println(s.search(3));
		
		//Can add or remove at index because extends Vector class
	}

}
