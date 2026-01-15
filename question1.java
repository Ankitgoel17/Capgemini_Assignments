import java.util.*;
class Employee{
    String name;
    int id;
    int salary;
 
void display_details(){
    System.out.println(name);
    System.out.println(id);
    System.out.println(salary);

}

}

public class question1 {
    public static void main(String[] args) {
        Employee e1=new Employee();
        e1.name="Ankit";
        e1.id=7;
        e1.salary=1000000;
        e1.display_details();


    }
    
}
