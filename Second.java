import java.util.Scanner;

class Employeenew {
    int Employeenumber;
    String name;
    float salary;

    Employeenew(int num,String ename,float esalary) {  // Constructer
        Employeenumber = num;
        name = ename;
        salary = esalary;

    }

    void displaydetails() {
        System.out.println(
                "Employee Name is" + name + " Employee Number is" + Employeenumber + " Employee Salary is" + salary);
    }

}

public class Second {

    public static void main(String[] args) {
        Employeenew object1 = new Employeenew(100,"Chetan",100);
        object1.displaydetails();
        Employeenew object2 = new Employeenew(200,"Rohan",150);
        object2.displaydetails();

    }
}
    

