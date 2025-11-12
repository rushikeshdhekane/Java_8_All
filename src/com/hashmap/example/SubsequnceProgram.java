package com.hashmap.example;

import java.util.Arrays;
import java.util.List;

public class SubsequnceProgram {

	public static void main(String[] args) {

		  Integer a[] = {5, 1, 22, 25, 6, -1, 8, 10};
		  List<Integer> a1 = Arrays.asList(a);
		  
		  Integer sequence[] = {1, 6, -1, 8};
		  
		  List<Integer> se =Arrays.asList(sequence);
		  System.out.println("sequence size :: "+se.size());
		  
		  System.out.println(isValidSubsequence(a1,se));

	}
	
	public static boolean isValidSubsequence( List<Integer> array, List<Integer> sequence ) 
	{
		int sequenceIndex = 0;
		for(Integer a : array) {
			
			if(sequenceIndex == sequence.size()) {
				break;
			}
			
			if(a.equals(sequence.get(sequenceIndex))) {
				sequenceIndex++;
			}
		}
		
		
		return sequenceIndex == sequence.size();
	}

}
