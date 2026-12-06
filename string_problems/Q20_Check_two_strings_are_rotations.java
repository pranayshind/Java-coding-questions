package string_problems;

import java.util.Scanner;

//two strings are rotatios onf each other only if bth strings length is equal and concatanation of first string itself should contains second string
//ex.str1=abcd str2cdba are both rotation hence,  abcd + abcd = abcdabcd if str 2 present in this then its rotation

public class Q20_Check_two_strings_are_rotations {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner in = new Scanner(System.in);
		String input1 = in.nextLine();
		String input2 = in.nextLine();
		
		if(input1.length()==input2.length() &&  (input1+input1).contains(input2)) {
			System.out.println("both strings are rotations");
		}
		else {
			System.out.println("not rotations");
		}
	}

}
