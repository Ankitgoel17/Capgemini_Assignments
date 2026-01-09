import java.util.*;
public class Question18 {
    static void decimaltoBinary(int decimal_number){
        int ans=0;
        int power=1;
        while(decimal_number>0){
            int digit=decimal_number%2;
            ans+=digit*power;
            power=power*10;
            decimal_number/=2;
        }
        System.out.println(ans);
    }
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int BinaryNumber=scan.nextInt();
        
        int k=0;
        int sum=0;
        while(BinaryNumber>0){
            int digit=BinaryNumber%10;
            if(digit!=0 && digit!=1){
                System.out.println("Invalid Binary Number");
                return ;
            }
             if(digit==1){
                 sum=sum+(int)Math.pow(2,k);
             }

                k++;
                BinaryNumber/=10;

            }
            System.out.println(sum);
            }
        System.out.println("Enter decimal number to convert to binary:");;
        int decimal_number=scan.nextInt();
        decimaltoBinary(decimal_number);
       /*  while(BinaryNumber>0){
            int digit=BinaryNumber%10;
            sum+=digit*Math.pow(digit,k);
            BinaryNumber/=10;
            k=k*2;
        }
        System.out.println(sum);*/

        
    }
    
}
