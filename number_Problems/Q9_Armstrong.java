package number_Problems;
import java.util.Scanner;

public class Q9_Armstrong {
	//153 = 1^3+ 5^3 +3^3
//	For each number:
//		1. Count its digits.
//		2. Extract each digit using % 10.
//		3. Raise each digit to the power of the total digits.
//		4. Calculate their sum.
//		5. Compare the sum with the original number.
//		6. If equal, print the number.
    public static void main(String[] args) {
        
    	Scanner sc = new Scanner(System.in);
        int input = sc.nextInt();
        
        //length of input
        int inputToFindLength = input;
        int length=0;
        while(inputToFindLength>0) {
        	length++;	
        	inputToFindLength =inputToFindLength/10;
        }
        System.out.println(length);
        
        //logic to find armstrong number
        int inputToFindArmstrongNumber = input;
        double sum=0;
        while(inputToFindArmstrongNumber>0) {
        	int temp= inputToFindArmstrongNumber%10;
        	sum=sum + Math.pow(temp, length);
        	inputToFindArmstrongNumber=inputToFindArmstrongNumber/10;
        }
        System.out.println(sum);
        
        //checking 
       //casting from double to int
        if((int) sum == input) {
        	System.out.println("Armstrong");
        }
        else {
        	System.out.println("not armstrong");
        }

    }

}
