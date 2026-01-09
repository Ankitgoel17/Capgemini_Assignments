import java.util.*;
public class question12 {
    static boolean is_primeNumber(int n){
      for(int i=2;i<n;i++){
        if(n%i==0){
            return false;
        }
      }
      return true;
    }
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int number=scan.nextInt();
        for(int i=2;i<number;i++){
            if(is_primeNumber(i)){
                System.out.println(i);
            }
        }
        
    }
    
}
