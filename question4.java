import java.util.*;
class HotelBooking{
    String guest_name;
    String room_type;
    int nights;

    HotelBooking(){
        System.out.println(" default constructor called");
    }
    HotelBooking(String name,String room,int night){//parametrised constructor
        this.guest_name=name;
        this.room_type=room;
        this.nights=night;
    }
    HotelBooking(HotelBooking h1){
        this.guest_name=h1.guest_name;
        this.room_type=h1.room_type;
        this.nights=h1.nights;

    }
    void display(){
        System.out.println("guest_name: "+ guest_name);
        System.out.println("Room type: "+room_type);
        System.out.println("No.of nights spend: "+nights);
    }

}

public class question4 {
    public static void main(String[] args) {
        HotelBooking h1=new HotelBooking();
        h1.display();
        HotelBooking h2=new HotelBooking("Ankit","3BHK",2);
        h1=new HotelBooking(h2);
        h1.display();
        h2.display();
        
    }
    
}
