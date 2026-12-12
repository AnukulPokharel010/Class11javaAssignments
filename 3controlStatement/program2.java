//2. Positive or Negative: Write a program to input a number and check whether it is positive or negative.
import java.util.Scanner;
public class program2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        
        System.out.println("Enter a number to check:");
        n=sc.nextInt();

        if(n>0) {
            System.out.println("Positive number");
        } else {
            System.out.println("Negative number");
        }
 sc.close();
    }
}
