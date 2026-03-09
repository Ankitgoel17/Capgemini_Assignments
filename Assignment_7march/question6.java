import java.util.*;

public class question6 {
    static int digit_sum(int m,int n){
        int sum1=0;
        int sum2=0;
        while(m>0){
            int digit=m%10;
            sum1+=digit;
            m=m/10;
        }
        while(n>0){
            int digit=n%10;
            sum2+=digit;
            n=n/10;
        }
         return Math.abs(sum1-sum2);
    }
    public static void main(String[] args) {
        int result=digit_sum(10,120 );
        System.out.println(result);
    }
    
}
