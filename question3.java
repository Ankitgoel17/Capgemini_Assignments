import java.util.*;
class Book{
    String title;
    String author;
    int price;


    Book(String title,String author,int price){
        this.title=title;
        this.author=author;
        this.price=price;

    }
    void display(){
        System.out.println(title);
        System.out.println(author);
        System.out.println(price);
    }

}

public class question3 {
    public static void main(String[] args) {
        Book b1=new Book("nothing is impoosible","Tom",4500);
        b1.display();
        
    }
    
}
