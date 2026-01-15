import java.util.*;
class Item{
    int itemCode;
    String itemName;
    int price;

Item(int code,String itemName, int price){
    this.itemCode=code;
    this.itemName=itemName;
    this.price=price;
}
int totalcost(int quantity){
    return quantity*price;
}

void display(int quatity){
    System.out.println("Item Code: " + itemCode);
    System.out.println("item name: "+ itemName);
    System.out.println("price: "+price);
    System.out.println("total cost for that item is "+ totalcost(quatity) );

}
}
public class question4 {
    public static void main(String[] args) {
        Item IT=new Item(123,"pen", 10);
        IT.display(7);
        
    }
    
}
