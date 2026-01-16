import java.util.*;

class CarRental{
    String customer_name;
    String car_model;
    int rental_days;

    CarRental(String name, String model, int days){
        this.customer_name=name;
        this.car_model=model;
        this.rental_days=days;
    }
    int total_cost(){
        int result=500*rental_days;
        return result;

    }
   void display(){
    System.out.println("Customer name: "+customer_name);
    System.out.println("car model: "+ car_model);
    System.out.println("Rental_days "+ rental_days);
    System.out.println("Total cost for "+ rental_days+" days rent " + total_cost());

   }
}

public class question6 {
    public static void main(String[] args) {
        CarRental c1=new CarRental("Ankit "," Seltos" ,5 );
        c1.display();
    }

    
}
