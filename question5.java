import java.util.*;

class MobilePhone{
    String brand;
    String Model;
    int price;

    MobilePhone(String brand1,String Model1,int price1){ //paramterized constructor
        this.brand=brand1;
        this.Model=Model1;
        this.price=price1;
}   
void display(){
    System.out.println(brand);
    System.out.println(Model);
    System.out.println(price);
} 
                                
}
public class question5 {
    public static void main(String[] args) {
        MobilePhone M1=new MobilePhone("Samsung","s23",48000);
        M1.display();
        
    }
    
}
