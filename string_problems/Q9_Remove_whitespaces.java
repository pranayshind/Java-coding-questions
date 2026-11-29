package string_problems;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;


public class Q9_Remove_whitespaces {

    public static void main(String[] args) {
        
    	Scanner in = new Scanner(System.in);
        String input = in.nextLine();
        
        //approach 1
        String s = input.replace("\s","");
        System.out.println(s);
        
        //approach2
        StringBuilder sb = new StringBuilder();
        
        for(int i=0;i<=input.length()-1;i++) {
        	char c= input.charAt(i);
        	if(!Character.isWhitespace(c)) {
        		sb.append(c);
        	}
        	
        }
        System.out.println(sb);
        
    
        
        
     
        
        		
    }
   
}
