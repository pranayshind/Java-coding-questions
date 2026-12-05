package string_problems;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;


public class Q10_Count_words_in_sentence {

    public static void main(String[] args) {
        
    	Scanner in = new Scanner(System.in);
        String input = in.nextLine();
        
        //approach1
        String[] strArray =   input.trim().split("\\s+");  //trims whitespace then  Splits the sentence wherever one or more whitespace characters occur.
        int count = strArray.length;
        System.out.println(count);
        
        //approach2
       /* Important condition:
        	if (!isWord) {
        	    count++;
        	    isWord = true;
        	}

        	When we encounter a non-whitespace character:
        	- If we were not already inside a word, a new word has started.
        	- Increase the count.
        	- Set isWord = true.
        	When we encounter whitespace:
        	isWord = false;

        	We are no longer inside a word.*/
        
        boolean word = false;
        int c=0;
        for(int i=0;i<=input.length()-1;i++) {
        	char ch =  input.charAt(i);
        	if(!Character.isWhitespace(ch)) {
        		if(!word) {
        		c++;
        		word = true;
        		}
        	}
        	else {
                word = false;
            }
        
        		
        	
        }
        System.out.println(c);
  
        
        
       
        
    
        
        
     
        
        		
    }
   
}
