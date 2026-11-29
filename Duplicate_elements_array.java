import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Duplicate_elements_array {
    public static void main(String[] args) {
        int[] arr = {1,2,1,4,2,5};
        Set<Integer> set = new HashSet<>();
        for(int n:arr){
            if(!set.add(n)){
                System.out.println(n);
            }
        }
       //or
       
        // Map<Integer, Integer> map = new HashMap<>();

        // for (int num : arr) {
        //     map.put(num, map.getOrDefault(num, 0) + 1);
        // }

        // for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
        //     if (entry.getValue() > 1) {
        //         System.out.println("Duplicate: " + entry.getKey());
        //     }
        // }

        // or 


        // for(int i=0;i<arr.length;i++){
        //     for(int j=i+1;j<arr.length;j++){
        //         if(arr[i]==arr[j]){
        //             System.out.println(arr[i]);
        //             break;
        //         }
        //     }
        // }
   
        }
}
