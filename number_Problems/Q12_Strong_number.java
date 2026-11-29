package number_Problems;
import java.util.Scanner;

public class Q12_Strong_number {
/*A strong number (also known as a factorion) is a positive integer that is equal to the sum of the factorials of its digits.
 145: 1! + 4! + 5! = 1 + 24 + 120 = 145
 
 Store the original number.
Extract the last digit using % 10.
Calculate the factorial of that digit.
Add the factorial to the sum.
Remove the last digit using / 10.
Repeat until the number becomes zero.
Compare the sum with the original number.
 */
	
	
	//logic to find factorial
	public static int factorial(int num) {
//		5!=5*4*3*2* =120
		int product = 1;
		for(int i=1;i<=num;i++) {
			product = product*i;
			
		}
		return product;
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		int input = sc.nextInt();
		int duplicateInput = input;
		
		
		
		int sum=0;
		while(input>0) {
			int temp = input%10;
			sum = sum + factorial(temp);
			input = input/10;	
		}
		
		if(sum == duplicateInput ) {
		System.out.println(duplicateInput+" is strong number");
		}
		else {
			System.out.println("not strong number");
		}
		
		

	}

}
