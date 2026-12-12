
//3. Write a Java program to calculate the average of array elements.
import java.util.Scanner;

public class program3 {
    public static void main(String[] args) {

        int arr[] = new int[10];
        int sum = 0;
        double average;

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter 10 elements of the array: ");
        for (int i = 0; i < 10; i++) {
            arr[i] = sc.nextInt();
        }

        // adding the elements
        for (int i = 0; i < 10; i++) {
            sum += arr[i];
        }
        average = sum / 10.0;
        System.out.println("Average of all elements in the array is: " + average);
        sc.close();
    }
}
