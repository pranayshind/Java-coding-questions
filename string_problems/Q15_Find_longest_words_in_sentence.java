package string_problems;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
/*Separate the sentence into individual words.
Maintain a variable to store the longest word.
Traverse each word.
Compare its length with the current longest word.
Update the longest word if the current word is longer.*/
class Q15_Find_longest_words_in_sentence {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		String input = in.nextLine();
		
		String[] strArray = input.split("\\s+");
		
		
	
		int maxLength = 0;
		String maxLengthString = null;
		
		
		for(int i=0;i<=strArray.length-1;i++) {
			
			if(strArray[i].length()> maxLength) {
				maxLength = strArray[i].length();
				maxLengthString = strArray[i];
				
			}
			
		}
		
		System.out.println(maxLengthString);
		
		

	}

}