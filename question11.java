import java.util.*;
public class question11 {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int number=scan.nextInt();
        boolean is_prime=true;
        for(int i=2;i<number;i++){
            if(number%i==0){
                is_prime=false;
            }
            
        }
        if(is_prime==true){
            System.out.println("prime number");

        }
        else{
            System.out.println("not prime number");
        }
    }
    
}
