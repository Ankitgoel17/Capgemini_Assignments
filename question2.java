import java.util.*;
class Book{
    static String library_name="Chitkara library";
    static void library(){
        System.out.println(library_name);
    }
    String title;
    String author;
    final String isbn;

    Book(String title1,String author1,String isbn1){
        this.title=title1;
        this.author=author1;
        this.isbn=isbn1;
    }
    void display(){
        System.out.println("Book title: "+title);
        System.out.println("Book Author: "+ author);
        System.out.println("Book number:"+isbn);
        
    }
}

public class question2 {
    public static void main(String[] args) {
        Book b1=new Book("abc","ab","1-2-3");
        System.out.println(b1 instanceof Book);
        b1.display();
       Book.library_name="abc";
       Book.library();
       b1.isbn="123";//gives error can not assign value to final variable.
       b1.display();

        
    }
    
}
