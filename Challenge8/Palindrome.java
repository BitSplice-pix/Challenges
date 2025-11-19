
import java.util.Scanner;

public class Palindrome{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Palindrome");
        System.out.print("Please Enter Your Number: ");
        int num = input.nextInt();
        boolean isPalindrome = isPalindrome(num);
        if (isPalindrome){
            System.out.println("The Number is a Palindrome Number!!");
        }else{
            System.out.println("The NUmber is Not a Plaindrome Number!!");
        }
    }
    public static boolean isPalindrome(int num){
        return num == Reverse(num);
    }

    public static int Reverse(int num) {
        int newNum = 0;
        while (num > 0) {
            int digit = num % 10;
            newNum = newNum * 10 + digit;
            num /= 10;
        }
        return newNum;
    }
    }