import java.util.*;
class CartItem{
    String item_name;
    int price;
    int quantity;

CartItem(){
    System.out.println("Cart made");
}
void add_item(String item,int price,int quantity){
    this.item_name=item;
    this.price=price;
    this.quantity=quantity;
    System.out.println("item added to the cart");
}
void remove_item(int qty){
    if (qty>0 && qty<=quantity){
        quantity=quantity-qty;
    }
    else{
        System.out.println("Invalid quantity");
    }
         }
         void display_cart_detail(){
            int cost_price=quantity*price;
            System.out.println("item name: "+ item_name);
            System.out.println("item price "+ price);
            System.out.println("number of item: "+ quantity);
            System.out.println("total cost: "+ cost_price);

         }
}

public class question10 {
    public static void main(String[] args) {
        CartItem c1=new CartItem();
        c1.add_item("pen ",10 , 5);
        c1.display_cart_detail();
        c1.remove_item(2);
        c1.display_cart_detail();
    }
    
}
