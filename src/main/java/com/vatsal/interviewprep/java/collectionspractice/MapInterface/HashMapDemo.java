package com.vatsal.interviewprep.java.collectionspractice.MapInterface;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Set;

import org.springframework.util.ResizableByteArrayOutputStream;

public class HashMapDemo {

	public static void main(String[] args) {
		HashMap<Integer, String> map = new HashMap<>(17, 0.5f);
		map.put(1, "Akshit");
		map.put(21, "Neha");
		map.put(302, "Shubham");
		map.put(40003, "Nishad");
		map.put(40003, "Kathane");
		map.put(null, "Vatsal");
		map.put(null, "Srivastava");
		//Put will replace
		//null is stored at 0 index of array of buckets
		
		System.out.println(map);
		
		System.out.println(map.get(3));
		System.out.println(map.get(90));
		System.out.println(map.containsKey(2));
		System.out.println(map.containsValue("Nishad"));
		
		Set<Integer> keys = map.keySet();
//		keys.forEach(i -> System.out.println(map.get(i))); 
		Set<Entry<Integer, String>> entries = map.entrySet();
		for(Entry<Integer, String> i : entries) {
			System.out.println(i.getKey() + " : " + i.getValue());
		}
		for(Entry<Integer, String> i : entries) {
			//Update In Map
			i.setValue(i.getValue().toLowerCase());
		}
//		System.out.println(map);
		map.remove(21);
		System.out.println(map.getOrDefault(22, "Key not found"));
		map.putIfAbsent(22, "New Key created Because it was absent");
		System.out.println(map.get(22));
		System.out.println(map.remove(31, "Nitin"));
		System.out.println(map);
		//Wrapper classes override hashcode and equals method to not be dependent on Memory address
		//hence replaces value of same key
		//But in case of custom class if not overridden it will cause insertion of 2 same entity 
		//with same value but will have different memory  
	}

}
