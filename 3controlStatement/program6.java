/*
1. Grade Calculator: Write a program to input marks and display the grade according to the following conditions:
	90–100: A+
	80–89: A
	70–79: B+
	60–69: B
	40–59: C
    Below 40: F

*/

import java.util.Scanner;
public class program6 {
    public static void main(String[] args) {
     Scanner sc=new Scanner(System.in);
          double marks;
        
        System.out.print("Enter your marks: ");
        marks=sc.nextDouble();

        if(marks>=90 && marks<=100) {
            System.out.println("A+");
        } else if(marks>=80 && marks<=89) {
            System.out.println("A");
        } else if(marks>=70 && marks<=79) {
            System.out.println("B+");
        } else if(marks>=60 && marks<=69) {
            System.out.println("B");
        } else if(marks>=40 && marks<=59) {
            System.out.println("C");
        } else if(marks<40) {
            System.out.println("F");
        } else {
            System.out.println("Invalid marks!");
        }
    sc.close();
    }
}
