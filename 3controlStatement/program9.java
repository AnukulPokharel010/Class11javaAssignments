//9. Day of the Week: 
// Write a program to input a number from 1 to 7 and display the corresponding day (1 = Sunday, 2 = Monday, etc.). Display "Invalid day" for other numbers.
import java.util.Scanner;

public class program9 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int day;

        System.out.print("Enter day number of week(1-7)");
        day=sc.nextInt();

        if(day==1) {
            System.out.println("Sunday");
        } else if(day==2) {
            System.out.println("Monday");
        } else if(day==3) {
            System.out.println("Tuesday");
        } else if(day==4) {
            System.out.println("Wednesday");
        } else if(day==5) {
            System.out.println("Thursday");
        } else if(day==6) {
            System.out.println("Friday");
        } else if(day==7) {
            System.out.println("Saturday");
        } else {
            System.out.println("Invalid Day number !!");
        }
 sc.close();
    }
}
