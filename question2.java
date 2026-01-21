import java.util.*;
class Employee{
    String name;
     int id;
     Employee(String name1,int id1){
        this.name=name1;
        this.id=id1;
     }
     void display_details(){
        System.out.println("name: " + name);
        System.out.println("id: "+id);
     }
     
}
class Manager extends Employee{
    int team_size;
    Manager(int team_size1){
        super("ankit",102);//call parent constructor
        this.team_size = team_size1;

    }
    void display_details(){
        super.display_details();
        System.out.println("team size:"+team_size);
    }

}
class Developer extends Employee{
    String programing_language;
    Developer(String name,int id,String programing_language){
        super( name, id);
        this.programing_language=programing_language;
    }
    void display_details(){
        super.display_details();
        System.out.println("programming language:"+ programing_language);
    }
}
class Intern extends Employee{
    int training_period;
    Intern(String name ,int id ,int training){
        super(name,id);//calls parent class constructor
        this.training_period=training;
    }
    void display_details(){
        super.display_details();
        System.out.println("traing period "+training_period);
    }
}

public class question2 {
    public static void main(String[] args) {
        Employee E1=new Employee("Ankit",123);
        E1.display_details();
        System.out.println("Manager details:");
        Manager M1=new Manager(5);
        M1.display_details();
        System.out.println("Developer details: ");
        Developer D1=new Developer("Tom",2,"java");
        D1.display_details();
        System.out.println("Intern details");
        Intern I1=new Intern("jack",3,5);
        I1.display_details();

        
    }
    
}
