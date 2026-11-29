package number_Problems;

public class Q2_Pallindrome_number {
	
	//A number is called a palindrome if it reads the same forward and backward.
	//rever number and check
//	Algorithm (Step-by-Step)
//	1.	Store the original number in a separate variable.
//	2.	Initialize reversed = 0.
//	3.	Extract the last digit using % 10.
//	4.	Append that digit to the reversed number.
//	5.	Remove the last digit using / 10.
//	6.	Repeat until the number becomes zero.
//	7.	Compare the reversed number with the original number.
//	8.	If equal, return true; otherwise, false.


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int number = 123321;
		int number1=number;
		int temp=0;
		while(number != 0) {
			int digit = number%10;
			temp = temp*10+digit;
			number =  number/10;
			
		}
		
		System.out.println(temp);
		
		if(number1==temp) {
			
		System.out.println("pallindrome");
		}
		else {
		
		System.out.println("not pallindrome");
		}
	}

}
