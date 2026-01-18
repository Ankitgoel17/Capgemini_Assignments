import java.util.*;
class Employee{
    static String company_name="Capgemini";

    String name;
  final  int id;
    String designation;
   static int total_employee=0;
    Employee(String name1,int id1,String designation1){
        this.name=name1;
        this.id=id1;
        this.designation=designation1;
        total_employee++;
    }
    static void total_Employee(){
        System.out.println("total_employee: "+ total_employee);
    }
    void display(){
        System.out.println("Company name: "+company_name);
        System.out.println("name: "+ name);
        System.out.println("id: "+ id);
        System.out.println("designation: "+designation);
    }
}

public class question3 {
    public static void main(String[] args) {
        Employee E1=new Employee("Ankit", 1, "analyst");
        E1.display();
        System.out.println(E1 instanceof Employee);

        
    }
    
}
