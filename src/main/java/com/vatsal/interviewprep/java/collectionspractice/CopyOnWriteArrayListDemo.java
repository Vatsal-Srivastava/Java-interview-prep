package com.vatsal.interviewprep.java.collectionspractice;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class CopyOnWriteArrayListDemo {

	public static void main(String[] args) {
		CopyOnWriteArrayList<Integer> list = new CopyOnWriteArrayList<>();
		//"Copy on Write" means that whenever a write operation
		//Like adding or removing an element
		//instead of directly modifying the existing list
		//new copy of the list is created, and the modification date is applied to that copy
		//It ensures that other thread reading the list while it's being modified are unaffected
		//Read Operation : Fast and direct , since they happen on a stable list without interference from modifications
		//Write Operation : A new copy of list is created for every modification
		// The reference to the list  is then updated so that subsequent reads use this new list
		
		//Read intensive Case
//		List<String> shoppingList = new ArrayList<>(); //weill throw error for below code
		List<String> shoppingList = new CopyOnWriteArrayList<>();
		shoppingList.add("Milk");
		shoppingList.add("Eggs");
		shoppingList.add("Bread");
		System.out.println("Initial Shopping List:" + shoppingList);
		
		for(String item : shoppingList) {
			//Try to modify list while reading
			System.out.println(item);
			if(item.equals("Eggs")) {
				shoppingList.add("Butter");	
				System.out.println("Added Butter while reading");
			}
		}
		System.out.println("Updated Shopping List:" + shoppingList);
	}

}
