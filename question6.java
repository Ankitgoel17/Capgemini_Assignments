import java.util.*;
class Vehicle{
    static int registration_fee=500;
    String owner_name;
    String vehicle_type;
    final int registration_number;

    static void set_registration( int a){
     registration_fee=a;
    }
    Vehicle(String name,String type,int number){
        this.owner_name=name;
        this.vehicle_type=type;
        this.registration_number=number;
    }
    void display(){
        System.out.println("owner name: " + owner_name);
        System.out.println("vehicle type:"+vehicle_type);
        System.out.println("registration number" + registration_number);
        System.out.println("registration fee"+registration_fee);
}}
public class question6 {

    public static void main(String[] args) {
        Vehicle v1=new Vehicle("Ankit","Bike",123);
        v1.display();
        Vehicle.set_registration(700);
        v1.display();
        System.out.println(v1 instanceof Vehicle);
        
    }
    
}
