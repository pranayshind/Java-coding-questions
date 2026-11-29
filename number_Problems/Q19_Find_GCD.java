package number_Problems;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Q19_Find_GCD {


	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner in = new Scanner(System.in);
		int a = in.nextInt();
		int b = in.nextInt();
		
		//1st approach
		//take the smallest number from input
		int min = Math.min(a, b);
		
		//iterate over it and find the i is divisble by both numbers or not, if yes update the i
		int gcd =1;
		for(int i=2;i<=min;i++) {
			if(a%i==0 && b%i==0) {
				gcd = i;
			}
		}
		
		System.out.println(gcd);
		
		
		//2nd approach
//		While(b!=0){
//			•	Calculate the remainder.(a%b)
//			•	Move the second number into the first variable.(a=b)
//			•	Move the remainder into the second variable.(b=rem)
//		
	
		
		while(b!=0) {
			int remainder = a%b;
			a = b;
			b= remainder;
		}
		System.out.println(a);
		
		

		

	}

}
