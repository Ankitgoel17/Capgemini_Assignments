import java.util.*;
class circle{
    double radius;

    circle(){
        System.out.println("default constructor: ");
    }

    circle(double r){
        this.radius=r;
    }
    void display(){
        System.out.println(radius);
    }
}

public class question2 {
    public static void main(String[] args) {
        circle c1=new circle();
        circle c2=new circle(5.23);
        c1.display();
        c2.display();
    }
    
}
