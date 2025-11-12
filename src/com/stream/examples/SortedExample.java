package com.stream.examples;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class SortedExample {

	public static void main(String[] args) {
		ArrayList<Integer> l = new ArrayList<>();
		l.add(0);
		l.add(5);
		l.add(35);
		l.add(15);
		l.add(20);
		l.add(25);
		
	List<Integer> l1 =	l.stream().sorted().collect(Collectors.toList());
	System.out.println(l1);
	
	l.stream().sorted((a,b)->((a<b)?1:(a>b)?-1:0)).forEach(a->System.out.println(a));
	
	}
}
