package com.vatsal.interviewprep.java.collectionspractice;

import java.util.Arrays;
import java.util.LinkedList;

public class LinkedListDemo {

	public static void main(String[] args) {
		LinkedList<Integer> linkedList = new LinkedList<Integer>();
		LinkedList<String> animals = new LinkedList<>(Arrays.asList("Cat", "Dog", "Elephant"));
		linkedList.add(1);
		linkedList.add(2);
		linkedList.add(3);
		linkedList.get(2); //O(n)
		linkedList.addLast(4); //O(1)
		linkedList.addFirst(0); //O(1)
		linkedList.getFirst(); //O(1)
		linkedList.getLast(); //O(1)
		linkedList.removeLast();  
		linkedList.removeFirst();
//		linkedList.removeFirstOccurrence(1);
//		linkedList.removeLastOccurrence(2);
//		linkedList.removeIf(x -> x%2 ==0);
		
		System.out.println(linkedList);
	}

}

//class Node{
//	public int value;
//	public Node next;
//}