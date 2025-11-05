package com.codegnan.java8;

import java.util.function.Function;

public class FunctionExample {

	public static void main(String[] args) {
		Function<Integer,Integer>f=i->i*i;
		System.out.println(f.apply(10));
		System.out.println(f.apply(7));
		
		Function<String,Integer> f1=i->i.length();
		System.out.println(f1.apply("Sreeja"));
		System.out.println(f1.apply("Siri"));
		
		
	}

}
