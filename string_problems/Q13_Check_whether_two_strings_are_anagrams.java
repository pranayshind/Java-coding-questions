package string_problems;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Q13_Check_whether_two_strings_are_anagrams {
/*	
	1.	Convert both strings into character arrays.
	2.	Sort both arrays.
	3.	Compare the sorted arrays.
	4.	If both arrays are equal, they are anagrams.
	Or
	1.	Check whether both strings have the same length.
	2.	Traverse the first string and increase the frequency of each character.
	3.	Traverse the second string and decrease the frequency.
	4.	If all frequencies become zero, the strings are anagrams.

*/
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner in = new Scanner(System.in);
		String input1 = in.nextLine();
		String input2 = in.nextLine();
		
		//approach1
		if (input1.length() != input2.length()) {
			System.out.println("Not Anagram");
			return;

		} else {
			String lowercase1 = input1.toLowerCase();
			String lowercase2 = input2.toLowerCase();

			char[] charArray1 = lowercase1.toCharArray();
			char[] charArray2 = lowercase2.toCharArray();

			Arrays.sort(charArray1);
			Arrays.sort(charArray2);

			if (Arrays.equals(charArray1, charArray2)) {
				System.out.println("Anagram");
			} else {
				System.out.println("not anagram");
			}

		}
		
		
		//approach 2
		if (input1.length() != input2.length()) {
			System.out.println("Not Anagram");
			return;

		} else {
			String lowercase1 = input1.toLowerCase();
			String lowercase2 = input2.toLowerCase();
			
			Map<Character,Integer> map = new HashMap<>();
			
			for(char c : lowercase1.toCharArray()) {
				map.put(c, map.getOrDefault(c, 0)+1); //frequency of each char
			}
			
			for(char c:lowercase2.toCharArray()) {
				
				if(!map.containsKey(c) || map.get(c)==0) {
					System.out.println("not anagram");
				}
				
				else {
					 map.put(c, map.get(c) - 1);
				}
				
			}
			
			System.out.println("anagram");
			
			
			
			
		}

	}

}
