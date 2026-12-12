//7. Largest of Three Numbers: Write a program to input three numbers and display the largest number.
import java.util.Scanner;
public class program7 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         double a, b, c;

        System.out.println("Enter three numbers:");
        a=sc.nextDouble();
        b=sc.nextDouble();
        c=sc.nextDouble();

        if(a>b && a>c) {
            System.out.println(a+ " is largest number among "+b +" and "+c);
        } else if(b>c) {
                System.out.println(b+ " is largest number among "+a +" and "+c);
        } else {
            System.out.println(c+ " is largest number among "+a +" and "+b);
        }
     sc.close();
    }
}
