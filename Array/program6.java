//6. Write a Java program to count even and odd numbers in an array.
import java.util.Scanner;
public class program6 {
    public static void main(String[] args) {
        int a[] = new int[10];
        int even=0,odd=0;
        Scanner sc=new Scanner(System.in);

        //entering elements for array
        System.out.println("Enter 10 array elements:");
        for (int i = 0; i < 10; i++) {
            a[i] = sc.nextInt();
        }

        for(int i=0;i<10;i++) {
            if(a[i]%2==0) {
                even++;
            } else {
                odd++;
            }
        }

        System.out.println("Number of even numbers in array: "+even);
        System.out.println("Number of odd numbers in array: "+odd);

        sc.close();
    }
}
