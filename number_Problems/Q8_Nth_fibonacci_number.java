package number_Problems;
import java.util.Scanner;

public class Q8_Nth_fibonacci_number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		  Scanner sc = new Scanner(System.in);
	        int input = sc.nextInt();
	        
	        if(input==0) {
	        	System.out.println(0);
	        }
	        if(input==1) {
	        	System.out.println(1);
	        }
	        int a=0;
	        int b=1;
	        
	        for(int i=2;i<=input;i++) {
	        	int c = a+b;
	     
	        	a=b;
	        	b=c;
	        }
	        
	        System.out.println(b);

	}

}
