/*
10. Character Checker: Write a program to input a character and check whether it is:
	An uppercase alphabet
	A lowercase alphabet
	A digit
    A special character
*/
import java.util.Scanner;

public class program10 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        char ch;

        System.out.print("Enter a character(single character): ");
        ch=sc.next().charAt(0);
         //this is used to input characters
        
        /*
        sc.next() used to input string but this stops at space.
        Example if user inputs Hello world it only inputs(returns) Hello leaving world
        unlike sc.nextLine which inputs(returns) whole line including space (until user presses enter)
        and then .charAt(0):
        every character in string has assigned index like array
        for example if user inputs: 
        hello then it will be like

        h      e     l     l     o
        (0)   (1)   (2)   (3)   (4)
        
        so in conclusion sc.next().charAt(0); returns first character in string(useful for this program).
        */


        if(ch>='A' && ch<='Z')  //alternative: ch>=65 && ch<=90
            {

            System.out.println("Uppercase Alphabet");

        } else if(ch>='a' && ch<='z') {     //alternative: ch>=97 && ch<=122

            System.out.println("Lowercase alphabet");

        } else if(ch>='0' && ch<='9') {     //alternative: ch>=48 && ch<=57

            System.out.println("Digit");

        } else {
            System.out.println("Special character");
        }
 sc.close();
    }
}
