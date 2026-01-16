import java.util.*;
class Book{
    String title;
    String author;
    int price;
    boolean availabiliy;

    Book(String title1,String author1,int price1,boolean a){
        this.title=title1;
        this.author=author1;
        this.price=price1;
        this.availabiliy=a;
    }
    String borrow_book(){
        if(availabiliy==true){
            return "you can borrow a book";
        }
        return "not available";
        
    }
    void display(){
        System.out.println("Booktitle:"+title);
        System.out.println("Author name: "+ author);
        System.out.println("price: " + price);
        System.out.println("bookavailable:" + availabiliy);
        System.out.println(borrow_book());
    }
}

public class question5 {
    public static void main(String[] args) {
        Book b1=new Book("abc","ab" , 1000,false);
        b1.display();
        
    }
    
}
