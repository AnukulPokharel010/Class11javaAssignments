//3. Voting Eligibility: Write a program to input a person's age and check whether they are eligible to vote (age 18 or above).
import java.util.Scanner;
public class program3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int age;

        System.out.print("Enter your age: ");
        age=sc.nextInt();

        if(age>=18 && age<=150) {
            System.out.println("You are eligible to vote");
        } else {
            System.out.println("You are not eligible to vote");
        }
     sc.close();
    }
}
