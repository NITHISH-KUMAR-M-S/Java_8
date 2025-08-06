package com.java_8.features;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ForEachMethod {

	public static void main(String[] args) {
		
		List<String> mov = Arrays.asList("Kubera", "Bahubali", "Kingdom", "Devil", "Hanuman");
		
		mov.forEach(m -> System.out.println(m));
		
		System.out.println(mov);
		
		mov.forEach(System.out::println);
		
		System.out.println();
		
		Collections.sort(mov);
		System.out.println(mov);
		
		System.out.println();
		
		Collections.sort(mov, (a, b) -> b.compareTo(a));
		System.out.println(mov);
	}

}
