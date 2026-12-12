//1. Even or Odd: Write a Java program to input an integer and check whether it is even or odd.
import java.util.Scanner;
public class program1{
    public static void main() {
        int n;
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number to check: ");
        n=sc.nextInt();

        if(n%2==0) {
            System.out.println("Even number");
        } else {
            System.out.println("Odd number");
        }
     sc.close();
    }
}