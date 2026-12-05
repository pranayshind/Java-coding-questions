package string_problems;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class Q18_Minimum_occuring_character {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		String input = in.nextLine();
		

		
		//covert string to lowercase and remove all trail spaces
		String trimInput = input.toLowerCase().trim();
		
		Map<Character,Integer>  map = new HashMap<>();
		
		//frequency of each char
		for(int i=0;i<=trimInput.toCharArray().length-1; i++) {
			map.put(trimInput.charAt(i), map.getOrDefault(trimInput.charAt(i), 0)+1);
		}
		
		//code to find min value of char
		int val=Integer.MAX_VALUE;
		char ch= ' ';
		
		for(Map.Entry<Character, Integer> entry : map.entrySet()) {
			if(entry.getValue()<val) {
				val = entry.getValue();
				ch = entry.getKey();
			}
		}
		
		System.out.println("character "+ch+" occurs "+val+" times");
		
		
		
		
		
		
	
	
		
		

	}

}