package string_problems;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

//Character.isDigit()

class Q19_Check_whether_strings_contains_only_digits {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		String input = in.nextLine();
		
		String trimInput = input.trim();
		System.out.println(trimInput);
		boolean flag = true;
		for(int i=0;i<=trimInput.toCharArray().length-1;i++) {
			char ch = trimInput.charAt(i);
			if(!Character.isDigit(ch)) {
				flag = false;
				System.out.println("string contains non digit character");
				break;
			}
			
			
		}
		
		if(flag) {
			System.out.println("String contains all digit characters");
		}
		
		
		
		
	
	
		
		

	}

}