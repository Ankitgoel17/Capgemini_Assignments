import java.util.*;
class Student{
    static String university_name="Chitkara University";
    String name;
    final int rollno_;
    char Grade;
   static int total_student=0;
   Student(String name1,int rollno_1,char grade){
    this.name=name1;
    this.rollno_=rollno_1;
    this.Grade=grade;
    total_student++;
}
static void total_students(){
    System.out.println(total_student);
}
    void display(){
        System.out.println("Student_name: " + name);
        System.out.println("Rollno."+rollno_);
        System.out.println("grade: "+ Grade);

        
    }

}

public class question5 {
    public static void main(String[] args) {
        
    
    Student s1=new Student("Ankit",12,'A');
    s1.display();
    System.out.println(s1 instanceof Student);
    Student.total_students();
    
}}
