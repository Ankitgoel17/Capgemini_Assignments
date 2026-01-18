import java.util.*;
class patient{
    static String hospitalName="Neelam hospital";
    String name;
    int age;
    String ailment;
    static int total_patient=0;

    patient(String name,int age,String ailment){
        this.name=name;
        this.age=age;
        this.ailment=ailment;
        total_patient++;
    }
    static void get_total_patient(){
        System.out.println("total patient: "+total_patient);
    }
    void display(){
        System.out.println("name: "+name);
        System.out.println("age: "+age);
        System.out.println("person disease: " + ailment);
    }
}

public class question7 {
    public static void main(String[] args) {
        patient p1=new patient("Ankit",5,"fever");
        p1.display();
        patient.get_total_patient();
        
    }
    
}
