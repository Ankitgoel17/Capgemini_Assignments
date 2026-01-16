import java.util.*;
class MovieTicket{
    String movie_name;
    int seat_number;
    int price;

    MovieTicket(String movie_name1){
        this.movie_name=movie_name1;
        this.seat_number=0;
        this.price=0;
    }
    void book_seat(int seat,int price){
        this.seat_number=seat;
        this.price=price;
        
    }
    void display(){
        System.out.println("movie: "+movie_name);
        System.out.println("seat number:"+seat_number);
        System.out.println("ticket price:"+ price);
    }
    
}
public class question9 {
    public static void main(String[] args) {
        MovieTicket M1=new MovieTicket("dhurandhar");
        M1.display();
        M1.book_seat(12,250);

        
    }

    
}
