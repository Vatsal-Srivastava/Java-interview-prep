package com.vatsal.interviewprep.java.collectionspractice.MapInterface;

import java.util.HashMap;
import java.util.LinkedHashMap;

public class LinkedHashMapDemo {

	public static void main(String[] args) {
		LinkedHashMap<String, Integer> Lmap= new LinkedHashMap<>(11, 08f, true);
		//Order is maintained
		//Uses Double Linked List (that why slower)
		//Above True is for access order anything that is accessed is put at the end
		//Not thread Safe
		Lmap.put("Orange", 10);
		Lmap.put("Apple", 20);
		Lmap.put("Banana", 30);
		
		Lmap.get("Apple");
		Lmap.get("Orange");
		//now order will be Banana Apple Orange // Least Recently used (by accessOrder : true above)
		//Cache eviction Strategy
		System.out.println(Lmap);
		
		
//		HashMap<String, Integer> map = new HashMap<>(17, 0.5f);
//		LinkedHashMap Lmapusingmap= new LinkedHashMap(map);
	}

}
