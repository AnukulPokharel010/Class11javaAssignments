//4. Write a Java program to find the largest element in an array.

import java.util.Scanner;

public class program4 {
    public static void main(String[] args) {

        int arr[] = new int[10];
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter 10 array elements:");
        for (int i = 0; i < 10; i++) {
            arr[i] = sc.nextInt();
        }

        //finding largest element in the array
        int largest = arr[0];

        for(int i=0;i<10;i++) {
            if(arr[i]>largest) {
                largest=arr[i];
            }
        }

        System.out.println("Largest element in the array is: " +largest);
        sc.close();
    }
}
