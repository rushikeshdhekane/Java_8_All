package com.execeptionExample;

public class Test {

	public static void main(String[] args) {
		
		int age = 65;
		
		if(age>60) {
			throw new TooOldException("please wait some more time age is already crossed marriage age");
		}
		else if(age<18) {
			throw new TooYoungException("you are elizible for marriage");
		}
		else {
			System.out.println("when match find then will send mail");
		}
	}
}
