/*
8. Electricity Bill: Write a program to calculate the electricity bill according to the units consumed:

•	Up to 20 units: Rs. 5 per unit
•	21–50 units: Rs. 7 per unit
•	51–100 units: Rs. 10 per unit
•	Above 100 units: Rs. 12 per unit

(For this question: use progressive billing; one used in tax calculation.)

*/
import java.util.Scanner;

public class program8 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        double units;

        System.out.print("Enter Units consumed:");
        units=sc.nextDouble();

        if(units<0) {
           System.out.println("Invalid unit entered!!");
        } else if(units<=20) {
             System.out.println("Electricity Bill= Rs. "+ (units*5));
        } else if(units<=50) {
            System.out.println("Electricity Bill= Rs. "+((20*5)+((units-20)*7)));
        } else if(units<=100) {
            System.out.println("Electricity Bill= Rs. "+((20*5)+(30*7)+((units-50)*10)));

        } else {
             System.out.println("Electricity Bill= Rs. "+((20*5)+(30*7)+(50*10)+((units-100)*12)));

        }
     sc.close();
    }
}
