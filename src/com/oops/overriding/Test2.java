package com.oops.overriding;

import java.io.IOException;

class Pq{
	public void m1() throws IOException{
		
	}
}

class Cq extends Pq{
	
}

public class Test2 {

	public static void main(String[] args) {
		Pq pq = new Cq();
		try {
			pq.m1();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
