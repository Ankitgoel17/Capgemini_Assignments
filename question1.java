import java.util.*;

import javax.sql.rowset.spi.SyncResolver;
class Animal{
    String name;
    int age;
    void sound(){
        System.out.println("Animsl makes voice:");
    }
}
class Dog extends Animal{
    void sound(){
        System.out.println("Dog is barking");
    }
}
class Cat extends Animal{
    void sound(){
        System.out.println("cat meow");
    }
}
class Bird extends Animal{
    void sound(){
        System.out.println("bird chirping");
    }
}

public class question1 {
    public static void main(String[] args) {
        Animal A1=new Animal();
        A1.sound();
        Dog d1=new Dog();
        d1.sound();
        Cat c1=new Cat();
        c1.sound();
        Bird b1=new Bird();
        b1.sound();
    }
    
}
