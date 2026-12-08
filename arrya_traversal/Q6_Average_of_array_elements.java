package arrya_traversal;

import java.util.Arrays;

public class Q6_Average_of_array_elements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {10, 10, 20, 30};
		
		float sum = 0;
		float avglength = arr.length;
		
		for(int i=0;i<=arr.length-1;i++) {
			sum=sum+arr[i];
			
		}
		double avg = sum/avglength;
		
		
		System.out.println(avg);
		
		

	}

}
