package com.vatsal.interviewprep.java.IMPQ;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

import com.vatsal.interviewprep.data.model.Employee;


class IdComparator implements Comparator<Employee>{

	@Override
	public int compare(Employee o1, Employee o2) {
		// TODO Auto-generated method stub
		return o1.getEmpId() - o2.getEmpId();
	}
	
}

public class ComparableVsComparator {

	public static void main(String[] args) {

//		ArrayList<Integer> marks = new ArrayList<Integer>();
//		marks.add(12);
//		marks.add(34);
//		marks.add(6);
//		System.out.println(marks);
//		Collections.sort(marks);
//		System.out.println(marks);
		
		// instead of marks there is Student Object {name; age; rollno} How will we sort
		// them Then we use comparable and comparator

		ArrayList<Employee> emps = new ArrayList<>();
		emps.add(new Employee("Ankit", "4362678901", 12));
		emps.add(new Employee("Nishad", "9780143626", 11));
		emps.add(new Employee("Vatsal", "9354774631", 45));
		emps.add(new Employee("Vatsal", "9354774631", 45));
		System.out.println(emps);
		
		//Comparable - Single variable logic
//		Collections.sort(emps);
//		System.out.println(emps);
		
		//Comparator - Multiple variable logic
		Collections.sort(emps, new IdComparator());
		System.out.println(emps);
		
		ArrayList<Employee> emps1 = new ArrayList<>();
		emps.add(new Employee("Ankit", "4362678901", 12));
		emps.add(new Employee("Nishad", "9780143626", 11));
		emps.add(new Employee("Vatsal", "9354774631", 45));
		emps.add(new Employee("Vatsal", "9354774631", 45));
		System.out.println(emps);
		Collections.sort(emps, new IdComparator());
		System.out.println(emps);
	}
}