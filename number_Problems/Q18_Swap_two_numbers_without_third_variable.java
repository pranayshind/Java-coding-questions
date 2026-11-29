package number_Problems;
import java.util.Scanner;

public class Q18_Swap_two_numbers_without_third_variable {


	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner in = new Scanner(System.in);
		int a = 3;
		int b = 4;
		
		a = a + b;//3+4=7
		b = a - b;//7-4=3
		a = a - b;//7-3=4
		
		System.out.println("a : "+a );
		System.out.println("b : "+b);

		

	}

}
