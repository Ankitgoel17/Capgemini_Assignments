import java.util.*;
class circle{
    double radius;

    circle(double radius){
        this.radius=radius;
    }

    double getcircumference(){
        return Math.PI*2*radius;

    }
    double getArea(){
        return Math.PI*radius*radius;
    }
     void display(){
        System.out.println("circumference of the circle "+getcircumference());
        System.out.println("Area of the circle "+getArea());
    }
}

public class question2 {
    public static void main(String[] args) {
        circle c=new circle(7.0);
        c.display();
        
    }
    
}
