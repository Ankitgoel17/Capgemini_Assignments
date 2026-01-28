import java.util.*;
class Student{
    int rollno;
    String name;
    int age;
    char grade;
    Student next;

    Student(int roll,String name1,int age1,char grade1){
        this.rollno=roll;
        this.name=name1;
        this.age=age1;
        this.grade=grade1;
        next=null;
        
    }

}
class StudentLinkedList {
    Student head;
    Scanner sc = new Scanner(System.in);
     void addAtBeginning() {
        System.out.print("Enter Roll, Name, Age, Grade: ");
        int roll = sc.nextInt();
        String name = sc.next();
        int age = sc.nextInt();
        char grade = sc.next().charAt(0);

        Student newNode = new Student(roll, name, age, grade);
        newNode.next = head;
        head = newNode;
    }
        void addAtEnd() {
        System.out.print("Enter Roll, Name, Age, Grade: ");
        int roll = sc.nextInt();
        String name = sc.next();
        int age = sc.nextInt();
        char grade = sc.next().charAt(0);

        Student newNode = new Student(roll, name, age, grade);

        if (head == null) {
            head = newNode;
            return;
        }

        Student temp = head;
        while (temp.next != null)
            temp = temp.next;

        temp.next = newNode;
    }
    void addAtPosition(int pos) {
        if (pos < 1) {
            System.out.println("Invalid position!");
            return;
        }

        System.out.print("Enter Roll, Name, Age, Grade: ");
        int roll = sc.nextInt();
        String name = sc.next();
        int age = sc.nextInt();
        char grade = sc.next().charAt(0);

        Student newNode = new Student(roll, name, age, grade);

        if (pos == 1) {
            newNode.next = head;
            head = newNode;
            return;
        }

        Student temp = head;
        for (int i = 1; i < pos - 1 && temp != null; i++)
            temp = temp.next;

        if (temp == null) {
            System.out.println("Position out of range!");
            return;
        }

        newNode.next = temp.next;
        temp.next = newNode;
    }
    void deleteByRoll(int roll) {
        if (head == null) {
            System.out.println("List is empty!");
            return;
        }

        if (head.rollno == roll) {
            head = head.next;
            System.out.println("Record deleted.");
            return;
        }

        Student temp = head;
        while (temp.next != null && temp.next.roll != roll)
            temp = temp.next;

        if (temp.next == null) {
            System.out.println("Student not found!");
        } else {
            temp.next = temp.next.next;
            System.out.println("Record deleted.");
        }
    }
    void search(int roll) {
        Student temp = head;

        while (temp != null) {
            if (temp.rollno == roll) {
                System.out.println("Found: " +
                        temp.rollno + " " +
                        temp.name + " " +
                        temp.age + " " +
                        temp.grade);
                return;
            }
            temp = temp.next;
        }
        System.out.println("Student not found!");
    }
    void updateGrade(int roll) {
        Student temp = head;

        while (temp != null) {
            if (temp.rollno == roll) {
                System.out.print("Enter new grade: ");
                temp.grade = sc.next().charAt(0);
                System.out.println("Grade updated successfully.");
                return;
            }
            temp = temp.next;
        }
        System.out.println("Student not found!");
    }
    void display() {
        if (head == null) {
            System.out.println("No records available.");
            return;
        }

        Student temp = head;
        while (temp != null) {
            System.out.println("Roll: " + temp.rollno +
                    ", Name: " + temp.name +
                    ", Age: " + temp.age +
                    ", Grade: " + temp.grade);
            temp = temp.next;
        }
    }
}

class question1{
    public static void main(String[] args) {
          StudentLinkedList list = new StudentLinkedList();
        Scanner sc = new Scanner(System.in);
        int choice, roll, pos;

        do {
            System.out.println("\n1.Add Begin 2.Add End 3.Add Position");
            System.out.println("4.Delete 5.Search 6.Display 7.Update Grade 0.Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    list.addAtBeginning();
                    break;
                case 2:
                    list.addAtEnd();
                    break;
                case 3:
                    System.out.print("Enter position: ");
                    pos = sc.nextInt();
                    list.addAtPosition(pos);
                    break;
                case 4:
                    System.out.print("Enter roll to delete: ");
                    roll = sc.nextInt();
                    list.deleteByRoll(roll);
                    break;
                case 5:
                    System.out.print("Enter roll to search: ");
                    roll = sc.nextInt();
                    list.search(roll);
                    break;
                case 6:
                    list.display();
                    break;
                case 7:
                    System.out.print("Enter roll to update grade: ");
                    roll = sc.nextInt();
                    list.updateGrade(roll);
                    break;
            }
        } while (choice != 0);
    }
}
        
    



    

