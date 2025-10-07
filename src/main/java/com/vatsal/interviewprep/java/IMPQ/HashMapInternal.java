package com.vatsal.interviewprep.java.IMPQ;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

public class HashMapInternal {

	public static void main(String[] args) {
		HashMap<String, Integer> friends = new HashMap<>();
		friends.put("Vatsal", 20);
		friends.put("Nishad", 25);
		friends.put("Nisha", 26);
		friends.put("Nishd", 27);
		friends.put("Nisad", 28);
		friends.put("Nihad", 29);
		friends.put("Nshad", 30);
		friends.put("ishad", 31);
		friends.put("Nishaa", 32);
		friends.put("Nishadb", 33);
		friends.put("Nishadc", 34);
		friends.put("Nishadd", 35);
		friends.put("Nishade", 36);
		friends.put("Nishadf", 37);
		friends.put("Nishadg", 38);
		friends.remove("Vatsal");
		//load factor - control resizing of the hashtable deafault = 0.75
		//Means trigger resizing when 75% full
		
		//Maximum limit of hashmap - no Limit but size() return Integer and intger has a limit
        //java 8 give mappingCount() return long value		
		
		//ConcurrentHashMap
		//Map implementation that can safely be used in concurrent or multi
		//threaded java program (Thread Safe)
		//concurrent is faster that hashtable beacuse it lockes only segment where hashtable locks object
		
		//Duplicate value not allowed will replace the value
		//Duplicate value allowed
		//no order
		//same hashCode() -  hash collison will use linked list (if to many value willl covert to BST)
		//Cocurrent Modification Exception - multiple thread perform action no same 
		friends.put(null, 12);
		friends.put(null, 14);
		System.out.println(friends);
		Iterator<Entry<String, Integer>> itr = friends.entrySet().iterator();
		while(itr.hasNext()) {
			Map.Entry<String, Integer> curr = itr.next();
			
//			if(curr.getKey().equals("Isahd")) { erorr dues to NUll key
//				itr.remove();
//			}
			if("ishad".equals(curr.getKey())){
				itr.remove();
			}
		}
		System.out.println(friends);
	}

}
