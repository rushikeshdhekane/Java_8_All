package com.hashmap.example;

import java.util.Arrays;
import java.util.List;

public class ProgramToMatchContainFromSequence {
	  public static boolean isValidSubsequence(
	    List<Integer> array, List<Integer> sequence ) 
	  {
		 boolean flag = false;
		 Integer previous_no_sequence = 0;
		 for (Integer se : sequence) {
			 for(Integer a: array) {
				 flag = se.equals(a);
				if(flag == true) {
					System.out.println("Matched sequence with array  :"+a+" sequence : "+se);
					break;
				}
			 }
			 if(flag == false) {
					break;
				}
		} 
	    return flag;
	  }
	  
	  public static void main(String[] args) {
		  Integer a[] = {5, 1, 22, 25, 6, -1, 8, 10};
		  List<Integer> a1 = Arrays.asList(a);
		  
		  Integer sequence[] = {5, 1, 22, 22, 25, 6, -1, 8, 10};
		  
		  List<Integer> se =Arrays.asList(sequence);
		  
		  System.out.println(isValidSubsequence(a1,se));
	  }
	}
