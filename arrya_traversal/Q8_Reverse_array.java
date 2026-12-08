package arrya_traversal;

import java.util.Arrays;

public class Q8_Reverse_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {10,10,20, 30,40,80,70,0,0};
		
		int[] empty = new int[arr.length];
		int index=0;
		for(int i=arr.length-1;i>=0;i--) {
			empty[index] = arr[i];
			index++;
		}
		
		System.out.println(Arrays.toString(empty));
		
		

	}

}
