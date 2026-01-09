import java.util.*;
public class question10 {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int a=scan.nextInt();
        int b=scan.nextInt();
        int n1=a;
        int n2=b;
        while(b!=0){
            int temp=b;
            b=a%b;
            a=temp;
        }
        int hcf=a;
        int lcm=n1*n2/hcf;
        System.out.println("lcm= " + lcm );
        System.out.println("hcf= "+hcf);
    }
    
}
