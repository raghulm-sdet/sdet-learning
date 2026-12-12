package com.raghul.sdet.revision;

import java.lang.reflect.Array;
import java.util.*;
import java.util.stream.*;

public class revise1 
{
	public static void main(String[] args)
	{
		List<Integer> nums = Arrays.asList(5,12,8,20,3);
		nums.forEach(n -> System.out.println(n));
		
		nums.stream()
		.filter(n -> n > 10)
		.forEach(n -> System.out.println(n));
		
		List<Integer> result = nums.stream()
				.filter(n -> n > 5)
				.map(n -> n*2)
				.collect(Collectors.toList());
		System.out.println(result);
		
		Map<String, Integer> marks = new HashMap<>();
		marks.put("Anu", 90); marks.put("Ravi", 35); marks.put("Kumar", 91);
		
			marks.entrySet().stream()
			.filter(e -> e.getValue() > 75)
			.forEach(e -> System.out.println(e.getKey()+ " - " +e.getValue()));
		
	}
}
