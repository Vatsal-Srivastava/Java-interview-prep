package com.vatsal.interviewprep.java.collectionspractice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Vector;

public class VectorDemo {

	public static void main(String[] args) {
		//It was introduced before Collection Framework and is synchronized, making it Thread safe
		//increment factor x2
		//not recommended in a single threaded environment
		Vector<Integer> vector1 = new Vector<>(5, 3);
//		Vector<Integer> vector2 = new Vector<>(Arrays.asList(2,3,4));
//		LinkedList<Integer> ll = new LinkedList<>();
//		Vector<Integer> vector2 = new Vector<>(ll);
//		vector1.add(1);
//		vector1.add(2);
//		vector1.add(2, 3);
//		vector1.get(1);
//		vector1.set(0, 4);
//		vector1.remove(3);
////		vector1.remove(index);
//		vector1.size();
//		vector1.isEmpty();
//		vector1.contains(1);//check if present
//		vector1.clear();
		
		ArrayList<Integer> list = new ArrayList<>();
		Thread t1 = new Thread(()-> {
			for(int i=0;i<1000;i++) {
				list.add(i);
			}
		});
		Thread t2 =  new Thread(()-> {
			for(int i=0;i<1000;i++) {
				list.add(i);
			}
		});
		
		t1.start();
		t2.start();
		
		try {
			t1.join(); //wait for thread to complete
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		try {
			t2.join(); //wait for thread to complete
		} catch (InterruptedException e) {
			e.printStackTrace();
		} 
		System.out.println("Length : " + list.size());
		//replace ArrayList with Vector output will be 2000
	}

}
