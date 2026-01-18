import java.util.*;
class Product{
    static String discount="5%";
    static void updateDiscount(String a){
        discount=a;
        System.out.println("from now onwards discount is :"+discount);
    }
    String product_name;
    double price;
    int quantity;
    final int product_id;

    Product(String productname1,double price1,int quantity1,int id){
        this.product_name=productname1;
        this.price=price1;
        this.quantity=quantity1;
        this.product_id=id;
    }
    void display(){
        System.out.println("Product name: "+ product_name);
        System.out.println("price: "+price);
        System.out.println("quantity: "+ quantity);
        System.out.println("product_id: "+product_id);
        System.out.println("Discount on that item: "+discount);

    }

}

public class question4 {
    public static void main(String[] args) {
        Product p1=new Product("Pen",10.5,2,1);
        p1.display();

        Product.updateDiscount("10%");
        p1.display();
        System.out.println(p1 instanceof Product);
    }

    
}
