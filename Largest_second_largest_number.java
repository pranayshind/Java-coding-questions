import java.util.Arrays;

public class Largest_second_largest_number {
    public static void main(String[] args) {
        int[] arr = {10,20,30,40};
        int largest=Integer.MIN_VALUE;
        int second_largest=Integer.MIN_VALUE;
        for( int num : arr){
            if(num>largest){
                second_largest = largest;
                largest = num;
            }
        }

        System.out.println(largest);
        System.out.println(second_largest);
    }
}
