import java.util.*;
public class question2 {
    public static void main(String[] args) {
        int[] arr={1,3,5,7,3};
        int index=-1;
        for(int i=0;i<arr.length;i++){
            int leftsum=0;int rightsum=0;
            for(int j=0;j<i;j++){
                leftsum+=arr[j];
            }
            for(int k=i+1;k<arr.length;k++){
                rightsum+=arr[k];            }
                if(leftsum==rightsum){
                    index=i;                }


        }
        System.out.println(index);
    }
    
}
