package number_Problems;
import java.util.Scanner;

public class Q14_Product_of_digits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner in = new Scanner(System.in);
		int input = in.nextInt();
		
		int product =1;
		while(input>0) {
			int temp = input%10;
			product = product * temp;
			input =input/10;
			
		}
		
		System.out.println(product);

	}

}
