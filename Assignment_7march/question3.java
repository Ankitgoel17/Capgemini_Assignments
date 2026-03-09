import java.util.*;

public class question3 {

    static void reverse(int[] arr,int left,int right){
        while(left<right){
            int temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
            left++;
            right--;
        }
    }
    public static void main(String[] args) {
        int [] arr={1,2,3,4,5};
        int d=3;
        int n=arr.length;
        reverse(arr, 0,n-1);
        reverse(arr, 0,d-1);// for right rotation
        reverse(arr, d+1,n-1);
    
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        }
    
}
