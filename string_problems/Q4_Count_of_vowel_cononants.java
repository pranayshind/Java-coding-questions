package string_problems;

import java.util.Scanner;

public class Q4_Count_of_vowel_cononants {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner in = new Scanner(System.in);
        String input = in.nextLine();
        
        int v=0;
        int c=0;
        
        //convert string to lowercase ad then into char array
        for(char ch : input.toLowerCase().toCharArray()) {
        	//check char is alphabet
        	if(ch>='a' && ch<='z' ) {
        		//check if char is vowel
        		if(ch == 'a' || ch =='e' || ch == 'i' || ch =='o' ||ch == 'u') {
        			
        			v++;
        		}
        		else {
        			c++;
        		}
        	}
        }
        
        System.out.println("vowels: "+v);
        System.out.println("consonants: "+c);

	}

}
