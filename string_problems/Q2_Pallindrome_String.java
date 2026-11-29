package string_problems;

import java.util.Scanner;

class Q2_Pallindrome_String {
    public static void main(String[] args){
    	Scanner in = new Scanner(System.in);
        String input = in.nextLine();
        
   
        //approach 1
        StringBuilder s = new StringBuilder(input).reverse();
        System.out.println(s);
        if(input.equals(s.toString())) {
        	System.out.println("pallindrome string");
        }
        else {
        	System.out.println("not pallindrome");
        }
        
        //approach 2
        //System.out.println(input.length()-1);
        String reverse = "";
        for(int i=input.length()-1; i>=0;i--) {
        	reverse=reverse+input.charAt(i);
        }
        System.out.println(reverse);
        if(reverse.equals(input)) {
        	
        	System.out.println("pallindrome string");
        }
        else {
        	System.out.println("not pallindrome");
        }
        
        //approach 3 : two pointer approach:This approach checks characters from both ends without creating a reversed string.
        //initialize both end points of string
        int left = 0;
        int right = input.length()-1;
        
        boolean isPallindrome=true;
        
        //iterate till right > left 
        while(left<right) {
        	
        	if(input.charAt(left)!=input.charAt(right)) {
        		isPallindrome=false;
        		break;
        	}
        	left++;
        	right--;
        	
        }
        if(isPallindrome) {
        	System.out.println("Pallindrome");
        }
        else {
        	System.out.println("not pallindrome");
        }
        
        
        
    }
    
}