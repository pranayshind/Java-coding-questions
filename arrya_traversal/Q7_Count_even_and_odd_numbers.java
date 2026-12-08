package arrya_traversal;

import java.util.Arrays;

public class Q7_Count_even_and_odd_numbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {10, 10, 20, 30, 45, 78, 13, 27};
		
		int even=0;
		int odd=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]%2==0) {
				even++;
			}
			else {	
			odd++;
			}
		}
		
		System.out.println(even);
		System.out.println(odd);
		
		
		

	}

}
