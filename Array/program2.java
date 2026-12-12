//2. Write a Java program to find the sum of all elements in an array.
import java.util.Scanner;
public class program2 {
    public static void main(String[] args){
        int arr[]= new int[10];
        int sum=0;
        Scanner sc= new Scanner(System.in);

        System.out.println("Enter 10 elements of the array: ");
        for(int i=0; i<10; i++){
            arr[i]=sc.nextInt();
        }
        
        //adding the elements of the array
        for(int i=0; i<10; i++){
            sum+=arr[i];
        }
        System.out.println("Sum of all elements in the array is: "+sum);
        sc.close();
    }
}

