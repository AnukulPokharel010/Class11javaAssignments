import java.util.Scanner;
public class sumOfTwoMatrix{
    public static void main(String[] args) {
        int a[][]=new int[2][2];
        int b[][]=new int[2][2];
        int c[][]=new int[2][2];
        int i, j;
        Scanner sc=new Scanner(System.in);
        //we can also write int[][] a=new int[2][2];

        System.out.println("\nEnter values for matrix a:");
        for(i=0;i<2;i++) {
            for(j=0;j<2;j++) {
                System.out.print("Enter value for "+i+", "+j+": ");
                a[i][j]=sc.nextInt();
            }
        }
        //getting values for matrix b
        System.out.println("\nEnter values for matrix b:");
        for(i=0;i<2;i++) {
            for(j=0;j<2;j++) {
                System.out.print("Enter value for "+i+", "+j+": ");
                b[i][j]=sc.nextInt();
            }
        }

        //printing a matrix
        
        System.out.println("\n Matrix a: ");
         for(i=0;i<2;i++) {
            for(j=0;j<2;j++) {
                System.out.print(a[i][j]+"\t");
            }
            System.out.println(" ");
        }

        //printing b matrix
        
        System.out.println("\n Matrix b: ");
         for(i=0;i<2;i++) {
            for(j=0;j<2;j++) {
                System.out.print(b[i][j]+"\t");
            }
            System.out.println(" ");
        }

        //adding the matrixes
         for(i=0;i<2;i++) {
            for(j=0;j<2;j++) {
               c[i][j]=a[i][j]+b[i][j];
            }
        }

        System.out.println("\n after adding the matrixes");
         for(i=0;i<2;i++) {
            for(j=0;j<2;j++) {
                System.out.print(c[i][j]+"\t");
            }
            System.out.println(" ");
        }
    }
}