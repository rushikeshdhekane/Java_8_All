package com.stream.examples;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class StringSortAccordingToLength {

	public static void main(String[] args) {
		List<String> l = new ArrayList<>();
		l.add("AAA");
		l.add("A");
		l.add("BB");
		l.add("AAAAA");
		l.add("AAAA");
		l.add("BBBB");
		System.out.println(l);
		
		//l.stream().sorted().forEach(System.out::println);
		
		Comparator<String> c = (s1,s2)->{
			int l1 = s1.length();
			int l2 = s2.length();
			return ((l1<l2)?-1:(l1>l2)?1:s1.compareTo(s2));
		};
		
		l.stream().sorted(c).forEach(System.out::println);
		
	}
}
