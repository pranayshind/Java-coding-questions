package number_Problems;
import java.util.Scanner;

public class Q15_Count_digits_iin_number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner in = new Scanner(System.in);
		int input = in.nextInt();
		
		int length =0;
		while(input>0) {
			length++;
			input =input/10;
			
		}
		
		System.out.println(length);

	}

}
