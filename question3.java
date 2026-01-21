import java.util.*;
class Vehicle{
    int maxspeed;
    String fuel_type;
    Vehicle(int maxspeed,String fuel){
        this.maxspeed=maxspeed;
        this.fuel_type=fuel;
    }
    void display(){
        System.out.println("max_speed: "+maxspeed);
        System.out.println("fuel_type "+fuel_type);
    }
}
class Car extends Vehicle{
    int seat_capacity;
    Car(int speed,String fuel,int seat_cap){
        super(speed,fuel);
        this.seat_capacity=seat_cap;
    }
    void display(){
        super.display();
        System.out.println("seat capacity: "+seat_capacity);
    }

}
class Truck extends Vehicle{
    double load_capacity;
    Truck(int speed,String fuel_type,double capacity){
        super(speed, fuel_type);
        this.load_capacity=capacity;
    }
    void display(){
        super.display();
        System.out.println("capacity :"+load_capacity);
    }
}
class Bike extends Vehicle{
    String type;
    Bike(int maxspeed,String fuel,String type){
        super(maxspeed, fuel);
        this.type=type;
    }
    void display(){
        super.display();
        System.out.println("Bike Type: "+type);
    }
}
public class question3 {
    public static void main(String[] args) {
        Vehicle v1=new Vehicle(100, "petrol");
        v1.display();
        System.out.println("Truck details");
        Vehicle T1=new Truck(70,"Diesel",40);
        T1.display();
        System.out.println("Bike details");
        Bike B1=new Bike(140,"Petrol","Sports");
        B1.display();
        System.out.println("Car details");
        Vehicle c1=new Car(200,"petrol",5);
        c1.display();
        
    }
    
}
