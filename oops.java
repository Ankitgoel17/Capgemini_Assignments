class Employee{
    int id;
    String name;
    double salary;


    Employee(int id1,String name1,double salary1){
        this.id=id1;
        this.name=name1;
        this.salary=salary1;
    }
    static ArrayList<String> max_salary(Employee[] emp,double salary){
        ArrayList<String> list=new ArrayList<>();
        for(Employee e:emp){
            if(e.salary>salary){
                list.add(e.name);
            }
        }
        if(list.size()==0){
            return  null;
        }
        return list;
    }
}

public class oops {
    
}
