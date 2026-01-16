import java.util.*;
class person{
    String name;
    int age;

    person(String name1,int age1){//parametrised constructor
        this.name=name1;
        this.age=age1;
    }
    person(person p){
        this.name=p.name;
        this.age=p.age;
    }
    void display(){
        System.out.println(name);
        System.out.println(age);
    }
}

public class question3 {
    public static void main(String[] args) {
        person p = new person("Ankit",21);
        p.display();
        person p1=new person(p);
        p1.display();
        
    }
    
}
