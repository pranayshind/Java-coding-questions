package string_problems;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
/*Separate the sentence into individual words.
Maintain a variable to store the shortest word.
Traverse each word.
Compare its length with the current shortest word.
Update the shortest word if the current word is shorter.*/
class Q16_Find_shortest_words_in_sentence {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		String input = in.nextLine();
		
		String[] strArray = input.split("\\s+");
		
		
	
		int minLength = Integer.MAX_VALUE;
		String minLengthString = null;
		
		
		for(int i=0;i<=strArray.length-1;i++) {
			
			if(strArray[i].length()< minLength) {
				minLength = strArray[i].length();
				minLengthString = strArray[i];
				
			}
			
		}
		
		System.out.println(minLengthString);
		
		

	}

}