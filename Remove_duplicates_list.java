import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Remove_duplicates_list {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(4);
        list.add(5);
        list.add(4);
        list.add(3);
       
        Set<Integer> set = new HashSet<>();
        for(int n:list){
            set.add(n);
        }
        System.out.println(set);

        //  for (Integer num : list) {
        //     if (!result.contains(num)) {
        
        //         result.add(num);
        //     }
        // }

    }
}
