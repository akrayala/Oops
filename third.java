import java.util.Scanner;

public class third{
  static int num = 10;
 void increment(){
    num = num + 1;
 }
    public static void main(String[] args) {
        third object1 = new third();
        third object2 = new third();
        third object3 = new third();
        object1.increment();
        object2.increment();
        object3.increment();
        System.out.println(object1.num);
        System.out.println(object2.num);
        System.out.println(object3.num);
    }
}
    

