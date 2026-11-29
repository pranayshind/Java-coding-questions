package number_Problems;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Q21_Check_even_odd_without_module {


	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner in = new Scanner(System.in);
		int a = in.nextInt();
		
//		In binary:
//			- Even numbers always have the last bit as 0.
//			- Odd numbers always have the last bit as 1.
			
			  if ((a & 1) == 0) {
		            System.out.println("Even Number");
		        } else {
		            System.out.println("Odd Number");
		        }
			  
			  //or
			  
			  if ((a / 2) * 2 == a) {
				    System.out.println("Even");
				} else {
				    System.out.println("Odd");
				}
		

		

	}

}
