import java.util.*;
class Student{
    String name;//instance variable
    int rollno ;//instance variable
    int marks;//instance variable
  

    Student(String name1,int rollno1,int marks1){
        this.name=name1;
        this.rollno=rollno1;
        this.marks=marks1;
    }
public String check_grade(){
    if(marks>=90){
        return "O";
    }
    else if(marks>=80){
        return "A";
    }
    else if(marks>=70){
        return "C";
    }
    else{
        return "F";
    }}
   void display(){
      System.out.println(name);
      System.out.println(rollno);
      System.out.println(marks);
      System.out.println("Student grade based upon their marks: "+ check_grade());
      

    }

}
public class question6 {
    public static void main(String[] args) {
        Student s1= new Student("Ankit", 117, 80);
        s1.display();
        
    }
    
}
