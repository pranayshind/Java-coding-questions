package number_Problems;
import java.util.Scanner;

public class Q7_Fibonacci {
	
	/*Initialize first = 0.
			2.	Initialize second = 1.
			3.	Print the first number.
			4.	Print the second number.
			5.	Calculate next = first + second.
			6.	Print next.
			7.	Update first = second.
			8.	Update second = next.
			9.	Repeat until N terms are printed
*/

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int input = sc.nextInt();
        
        int a=0;
        int b=1;
        System.out.println(a);
        System.out.println(b);
        for(int i=3;i<=input;i++) {
        	int c = a+b;
        	System.out.println(c);
        	a=b;
        	b=c;
        }

       
    }
    
}
