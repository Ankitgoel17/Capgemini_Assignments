import java.util.*;

public class question4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int [] arr=new int[5];
        for(int i=0;i<5;i++){
            arr[i]=sc.nextInt();
        }
        int max1=Integer.MIN_VALUE;
        int max2=Integer.MIN_VALUE;
        for(int i=0;i<5;i++){
            if(arr[i]>max1){
                max2=max1;
                max1=arr[i];
            }
            else if (arr[i]>max2 && arr[i]!=max1) {
                max2=arr[i];
                
            }
            else{
                continue;
            }
        }
        System.out.println("Second largest element is: " + max2);
    }
    
}
