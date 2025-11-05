package com.codegnan.java8;

import java.util.Collection;
import java.util.List;
import java.util.function.Predicate;

public class PredicateExample {

	public static void main(String[] args) {
		Predicate<Integer> p=i->i>10;
		System.out.println(p.test(20));
		
		Predicate<String>p1=i->i.length()>3;
		System.out.println(p1.test("hiiii"));
		
		Collection<String> c1=List.of();
		Collection<String> c2=List.of("apple","banana","Cherry");
		Predicate<Collection> isEmptyCollection=c->c.isEmpty();
		System.out.println(c1.isEmpty());
		System.out.println(c2.isEmpty());
	}

}
