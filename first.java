import java.util.Scanner;

class Employee{
    int Employeenumber;
    String name;
    float salary;
    Employee(){
        Employeenumber = 100;
        name = "Chetan";
        salary = 1000;
        
    }
    void displaydetails(){
        System.out.println("Employee Name is" + name + " Employee Number is" + Employeenumber + " Employee Salary is" + salary);
    }

}

public class first{

    public static void main(String[] args) {
       Employee object1 = new Employee();
       object1.displaydetails();
       Employee object2 = new Employee();
       object2.displaydetails();
        
    }
}