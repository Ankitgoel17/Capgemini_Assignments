import java.util.*;


public class question7 {
    static int count_carry(int m,int n){
        int count=0;
        int carry=0;
        while(m>0 || n>0){
            int d1=m%10;
            int d2=n%10;
            int sum=d1+d2+carry;
            if(sum>=10){
                carry=1;
                count++;
            }
            else{
                carry=0;
            }
            m=m/10;
            n=n/10;

        }
        return count;
    }
    public static void main(String[] args) {
        int ans=count_carry(451, 349);
        System.out.println(ans);
        
    }
    
}
