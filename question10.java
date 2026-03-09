import java.util.*;
public class question10 {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6,7,8,9};
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int num:arr){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        for(int key: map.keySet()){
            
        }
    }
    
}
