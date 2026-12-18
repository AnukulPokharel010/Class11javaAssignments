
//7. Write a Java program to search for an element in an array.
import java.util.Scanner;

public class program7 {
    public static void main(String[] args) {
        String a[] = new String[10];
        String target;
        Scanner sc = new Scanner(System.in);

        // entering elements for array
        System.out.println("Enter 10 array elements(name):");
        for (int i = 0; i < 10; i++) {
            a[i] = sc.nextLine();
        }

        System.out.println("Enter target name to search in array: ");
        target = sc.nextLine();

        for (int i = 0; i < 10; i++) {
            if (a[i].equals(target)) {

                 /*
                 we could have used == here but we didn't cause it compares the reference of the string and not the value of the string. 
                 So we used equals() method to compare the value of the string.
                 those reference and value is different thing, cause in java two different string objects (objects here are actual
                objects in memory which are disguised as variables and hold value of the string) can have same value but different reference and vice versa. 
                 So we used equals() method to compare the value of the string.
                 */
                System.out.println("Element found at index: " + i +" at number "+(i+1));
                break;
            }
        }
        sc.close();
    }
}
