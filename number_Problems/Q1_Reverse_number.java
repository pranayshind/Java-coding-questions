package number_Problems;
public class Q1_Reverse_number {
	
	
//	1. Extract the last digit using % 10.
//	2. Multiply the current reverse number by 10 to make space for a new digit.
//	3. Add the extracted digit.
//	4. Remove the last digit from the original number using / 10.
//	5. Repeat until the original number becomes zero.
//	The important formula is:
//	\[
//	reverse = reverse \times 10 + digit
//	\]
    public static void main(String[] args) {
        int input = 15467;
        int temp=0;
        while(input > 0) {
        	int digit = input%10;
        	temp = temp*10+digit;
        	input=input/10;
        }
        
        System.out.println(temp);
    }
}
