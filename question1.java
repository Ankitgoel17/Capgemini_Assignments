import java.util.*;
class Book{
    String title;
    String author;
    int price;

    Book(){
        System.out.println("default constructor");
    }
    Book(String title1, String author1, int price1){
        this.title=title1;
        this.author=author1;
        this.price=price1;
    }
    void display(){
        System.out.println(title);
        System.out.println(author);
        System.out.println(price);

    }

}


public class question1 {
    public static void main(String[] args) {
        Book b1=new Book();
        Book b2=new Book("ABC","ab",1000);
        b2.display();
        b1.display();
    }
    
}
