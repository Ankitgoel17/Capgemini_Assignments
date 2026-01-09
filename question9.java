import java.util.*;
public class question9 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int number=sc.nextInt();
        int original=number;//save the original
        int digit=0;//initialize digit with 0

        int temp=number;//strore number in temp to perform operation
        while(temp>0){
            temp=temp/10;
            digit++;// calculate the number of digits
        }
         
        temp=number;//again store in number
        int sum=0;//initialize sum with 0
        while(temp>0){
           int d=temp%10;
            sum+=Math.pow(d, digit);//calculate the sum
            temp=temp/10;
        }
        if(sum==original){
            System.out.println("Armstrong number");//check for armstrong number
        }
        else{
            System.out.println("not armstrong number");
        }

        
    }
    
}
