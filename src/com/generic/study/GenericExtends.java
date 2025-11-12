package com.generic.study;

public class GenericExtends<T extends Number> {

	//GenericExtends<String> genericExtends = new GenericExtends<>(); //this is CE because String is not child class of Number
	
	GenericExtends<Integer> genExtends1 = new GenericExtends<>();
}
