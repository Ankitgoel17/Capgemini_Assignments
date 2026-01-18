import java.util.*;
class BankAccount{
    static String bankName="chitkara bank";
    private static int total_accounts=0;

    private final int accountnumber;
    private String account_holder_name;
    private double balance;

    public BankAccount(int accountnumber1,String account_holder,double balance1){
        this.accountnumber=accountnumber1;
        this.account_holder_name=account_holder;
        this.balance=balance1;
        total_accounts++;//no of time constructor called account increase
    }
    public static void gettotal_account(){
        System.out.println("total account in balance is :"+ total_accounts);
    }
     void display(){
        System.out.println("bank name :"+ bankName);
        System.out.println("account_number "+ accountnumber);
        System.out.println("account_holder_name: "+ account_holder_name);
        System.out.println("total balance: "+balance);

    }


}
public class question1 {
    public static void main(String[] args) {
        BankAccount b1=new BankAccount(1,"Ankit goel", 200000);
        BankAccount b2=new BankAccount(2,"ram",10000 );

        if(b1 instanceof BankAccount){
            b1.display();
        }
        System.out.println();
        if(b2 instanceof BankAccount){
            b2.display();
        }
            System.out.println("Total no.of bank_account is:");
         BankAccount.gettotal_account();
        
    }
    
}
