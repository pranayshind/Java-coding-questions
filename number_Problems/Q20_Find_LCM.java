package number_Problems;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Q20_Find_LCM {

//	Find the maximum of the two numbers.
//	Start checking multiples from that maximum.
//	Check whether the current number is divisible by both numbers.
//	The first number satisfying both conditions is the LCM.
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner in = new Scanner(System.in);
		int a = in.nextInt();
		int b = in.nextInt();
		
		//find the greatest number
		int max = Math.max(a, b);
		
		//run indefinite loop
		while(true) {
			
			//check if max is divisible by both
			if(max%a==0 && max%b==0) {
				System.out.println("LCM: "+ max);
				break;
			}
			//if not go to next
			max++;
		}
		

		

	}

}
