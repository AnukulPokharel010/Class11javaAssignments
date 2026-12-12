//5. Write a Java program to find the smallest element in an array.

import java.util.Scanner;

public class program5 {
    public static void main(String[] args) {

        int arr[] = new int[10];
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter 10 array elements:");
        for (int i = 0; i < 10; i++) {
            arr[i] = sc.nextInt();
        }

        //finding smallest element in the array
        int smallest = arr[0];

        for(int i=0;i<10;i++) {
            if(arr[i]<smallest) {
                smallest=arr[i];
            }
        }

        System.out.println("smallest element in the array is: " +smallest);
        sc.close();
    }
}

