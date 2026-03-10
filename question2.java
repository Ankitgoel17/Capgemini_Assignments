import java.util.*;

public class question2 {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,3,2,1};
        int ans=0;
        for(int i=1;i<arr.length-1;i++){
            if(arr[i]>arr[i-1] && arr[i]>arr[i+1]){
                ans=arr[i];
            }
        }
        System.out.println(ans);
    }
    
}
