package com.vatsal.interviewprep.java.collectionspractice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;


//class StringLengthComparator implements Comparator<String> {
//
//	@Override
//	public int compare(String s1, String s2) {
//		return s2.length() - s1.length();
//	}
//	
//}

public class ArrayListDemo {

	public static void main(String[] args) {
//		int[] arr = new int[5];
//		List<String> list1 = Arrays.asList("MOnday", "Tuesday");
//		List<Integer> list2 = Arrays.asList(arr); //return fixed size array does not allow add or remove, only set allowed
//		List<Integer> list3 = new ArrayList<>(list2); //to make above list modifiable
//		List.of(1,2,3) returns fixed list not even set is allowed
//		System.out.println(arr[6]); //Fixed array causes issue
//		List<Integer> arr = new ArrayList<>();
		ArrayList<Integer> arr = new ArrayList<>(10); //intialCapacity = 10 size still 0
		arr.add(1); //0
		arr.add(5); //1
		arr.add(80);//2
		System.out.println(arr.size());
		
		arr.add(2, 50); //inserts at index
		
		
		
		for(int i=0;i<arr.size();i++) {
			System.out.println(arr.get(i));
		}
		arr.set(3, 89); // replaces at index
		
		for(int num : arr) {
			System.out.println(num);
		}
		
		arr.trimToSize(); // reduce capacity to size
		
		System.out.println(arr.contains(5));
		System.out.println(arr.contains(50));
		System.out.println(arr); //toString Method
		arr.remove(2);
//		arr.forEach(num-> System.out.println(num));
		arr.forEach(System.out::println);
		// INteger[] array1 = list.toArray(new Integer[0]);
		List<String> list1 = Arrays.asList("Banana", "Apple", "Date");
//		Collections.sort(arr); //does return anythin sorts the list
		list1.sort(null);
//		list1.sort(new StringLengthComparator());
//		list1.sort((a, b) -> b.length() - a.length());
		
//		Comparator, comparable
		System.out.println(arr.get(3));
		
	}

}
