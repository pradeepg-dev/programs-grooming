package org.stream.api;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Problems {
	public static void main(String[] args) {

//		Stream st1 = Stream.of(10, 20, 30, 40, 50);
//		st1.forEach(e -> System.out.println(e));
//
//		List<Integer> st2 = Arrays.asList(5, 10, 15, 20, 30, 40);
//		st2.stream().forEach(e -> System.out.println(e));
//
//		ArrayList al = new ArrayList<>();
//		al.add(11);
//		al.add(22);
//		al.add(33);
//		al.stream().forEach(e -> System.out.println(e));

		
//		  Given a list of integers, find out all the even numbers that exist in the
//		  list using Stream functions?
		 

//		List<Integer> st2 = Arrays.asList(5, 10, 15, 20, 30, 40);
//		st2.stream().filter(e -> e % 2 == 0)
//					.forEach(e -> System.out.println(e));
		
		/*
		 *  Given a list of integers, find out all the 
		 *  numbers starting with 1 using Stream functions?
		 */
		
//		List<Integer> al = Arrays.asList(5, 10, 15, 20, 30, 40);
//		al.stream().map(e->e+"")
//				   .filter(e->e.startsWith("1"))
//				   .forEach(System.out::println);
		
		
		/*
		 *Given a list of integers, find out duplicate elements
		 */
		  List<Integer> al = Arrays.asList(5, 10, 15, 20, 30, 40);
		  
		  HashSet set =new HashSet<>();
		  List a=  al.stream()
				  .filter(e->!(set.add(e)))
				  .collect(Collectors.toList());
		  			System.out.println(a);
		  
		  /*
		   * Set<Integer> set = new HashSet();
          		 myList.stream()
                .filter(n -> !set.add(n))
                .forEach(System.out::println);
		   */
		
		

	}
}
