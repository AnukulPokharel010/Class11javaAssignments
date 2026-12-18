//8. Write a Java program to reverse an array.
import java.util.Scanner;
public class reverseArray{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a[]=new int[9];
        int temp,start,end;
        start=0;
        end=9;
        System.out.println("Enter 10 numbers for array");
        for (int i = 0; i < 10; i++) {
            a[i]=sc.nextInt();
        }

        System.out.println("Current array: ");
         for (int i = 0; i < 10; i++) {
            System.out.print(a[i]+"\t");
        }
        
        //reverse
        while(start<end) {
            /*
            logic used:
            let
            a[start] is a
            a[end] is b
            temp=a
            a=b;
            b=temp;


            */
            temp=a[start];
            a[start]=a[end];
            a[end]=temp;
            start ++;
            end--;

        }
        System.out.println("Reversed array: ");
         for (int i = 0; i < 10; i++) {
            System.out.print(a[i]+"\t");
        }
    }
}