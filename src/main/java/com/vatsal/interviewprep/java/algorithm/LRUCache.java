package com.vatsal.interviewprep.java.algorithm;

import java.util.LinkedHashMap;
import java.util.Map.Entry;

public class LRUCache<K, V> extends LinkedHashMap<K, V>{
	
	private int capacity;
	
	public LRUCache(int capacity) {
		super(capacity, 0.75f, true);
		this.capacity = capacity;
	}
	
	

	@Override
	protected boolean removeEldestEntry(Entry<K, V> eldest) {
		return size()>capacity;
	}



	public static void main(String[] args) {
		LRUCache<String, Integer> studentMap = new LRUCache<>(3);
		studentMap.put("Bob", 99);
		studentMap.put("Alice", 89);
		studentMap.put("Ram", 91);
		studentMap.get("Bob"); //Alice removed this time because bob was recently used
//		studentMap.put("Bob", 100);
		studentMap.put("Vipul", 89);
		System.out.println(studentMap);
		//Things to remember for LRU Cache
		//1. LinkedHashMap - to store order
		//2. acccesOrder == true
//		In LinkedHashMap,
//
//		accessOrder = false → iteration order is insertion order.
//
//		accessOrder = true → iteration order is access order (recently accessed entries move to the end).
		//3. removeEldestEntry()
//		removeEldestEntry(Map.Entry<K,V> eldest) in LinkedHashMap is a hook method you can override.
//
//		It’s called after every put.
//
//		If it returns true, the eldest entry (head of the map) is removed.
//
//		Default implementation returns false (so nothing is ever auto-removed).
//
//		👉 Example for LRU:
//
//		@Override
//		protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
//		    return size() > capacity; // remove when cache exceeds limit
//		}
//
//
//		So:
//
//		eldest = the least recently inserted/accessed entry (depending on accessOrder).
//
//		You decide whether to evict it.
		
	}
}

