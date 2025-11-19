
import java.util.Scanner;

public class Patterns {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Lets Print Pattern!");
        System.out.print("Please Enter the number of rows: ");
        int row = input.nextInt();
        rightHalfPyramid(row);
        reverseRightHalfPyramid(row);
        leftHalfPyramid(row);
    }

    public static void reverseRightHalfPyramid(int maxrow) {
        System.out.println("Here is the Reverse Right Half Pyramid");
        int row = maxrow;
        while (row > 0) {
            int i = 0;
            while (i < row) {
                System.out.print("* ");
                i++;
            }
            System.out.println("");
            row--;

        }
    }

    public static void rightHalfPyramid(int maxrow) {
        System.out.println("Here is the Right Half Pyamid");
        int row = 0;
        while (row < maxrow) {
            System.out.print("*");
            int i = 0;
            while (i < row) {
                System.out.print(" *");
                i++;
            }
            System.out.println();
            row++;
        }
    }

    public static void leftHalfPyramid(int maxrow) {
        System.out.println("Here is the Left Half Pyramid!");
        int row = maxrow;
        while (row > 0) {
            //this loop prints spaces
            int j = 0;
            while (j < row - 1) {
                System.out.print("  ");
                j++;
            }
            //this loop prints stars
            int i = 0;
            while (i <= (maxrow - row)) {
                System.out.print("* ");
                i++;
            }
            System.out.println();
            row--;
        }

    }
}
