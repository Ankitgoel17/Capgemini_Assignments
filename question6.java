import java.util.*;
public class question6 {
    public static void main(String[] args) {
        int[] arr={1,2,3,4};
        int count=0;
        for(int i=0;i<arr.length;i++){
            for(int j=i;j<arr.length;j++){
                int even=0;
                int odd=0;
                if(arr[j]%2==0){
                    even++;
                }else{
                    odd++;
                }

            
            if(odd%2==1 && even%2==0){
                count++;
            }}
        }
        System.out.println(count);
        
    }
    
}
