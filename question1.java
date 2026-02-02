import java.util.*;

public class question1 {
    static void sort_marks(int[] arr){
        int n=arr.length;
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-i-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
    }
    public static void main(String[] args) {
        int [] arr={2,4,3,1,6};
        sort_marks(arr);
        System.out.println(Arrays.toString(arr));

        
    }
    
}
