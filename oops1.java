/*Create class Employee

Attributes:

id

name

salary

department

Task:

Find employees with salary > 50000 */
import java.util.*;

import javax.sql.rowset.spi.SyncResolver;
class Employee{
    String name;
    int salary;
    String department;

    Employee(String name1,int salary1, String department1){
        this.name=name1;
        this.salary=salary1;
        this.department=department1;
    }
}
class book{
    int student_id;
    String name;
    double marks;

    book(int id,String name1,double marks1){
        this.student_id=id;
        this.name=name1;
        this.marks=marks1;
    }

    static int average_marks(book[] arr){
        double sum=0;
        int n=arr.length;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i].marks;
        }
        return (int)(sum/n);

    }
}
public class oops1 {
    public static void main(String[] args) {
        
    
   /*  Employee e1=new Employee("ankit",50000,"it");
    Employee e2=new Employee("amit",40000,"hr");
    Employee[] emp={e1,e2};
   for ( Employee e: emp){
        if(e.salary>=50000){
            System.out.println(e.name);
        }}*/
       Scanner scan=new Scanner(System.in);
       book[] arr=new book[4];
       for(int i=0;i<arr.length;i++){
             int id=scan.nextInt();
             String name=scan.nextLine();
             double mark=scan.nextDouble();

             arr[i]=new book(id,name,mark);
       }
    
    int result=book.average_marks(arr);
    System.out.print(result);

}
}
