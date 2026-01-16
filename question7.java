import java.util.*;
class BankAccount{
    String accountholder;
    int account_number;
    double balance;

    BankAccount(String accountholder1,int account_number1,double balance1){
        this.accountholder=accountholder1;
        this.account_number=account_number1;
        this.balance=balance1;
    }
    void deposit(double amount){
        balance=balance+amount;
    }
    void withdrawmoney(double amount){
        if(amount<=balance){
            balance=balance-amount;
        }
        else{
            System.out.println("Insufficient balance");
        }
    }
    void display_account_details(){
        System.out.println(accountholder);
        System.out.println(account_number);
        System.out.println(balance);
    }
}



public class question7 {
    public static void main(String[] args) {
        BankAccount b1=new BankAccount("Ankit", 117, 1000);
        b1.display_account_details();
        b1.deposit(120000);
        b1.display_account_details();
        b1.withdrawmoney(121000);
        b1.display_account_details();
    }
    
}
