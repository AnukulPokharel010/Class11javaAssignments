//5. Pass or Fail: Write a program to input marks obtained by a student. Display "Pass" if marks are 40 or above; otherwise, display "Fail".
import java.util.Scanner;
public class program5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        double marks;

        System.out.print("Enter your marks: ");
        marks=sc.nextDouble();

        if(marks>=40.00 && marks<=100) {
            System.out.println("PASS");
        } else {
            System.out.println("FAIL");
        }
 sc.close();
    }
}
