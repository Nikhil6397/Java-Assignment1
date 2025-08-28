// Accept a number from user and display last digit of that number

import java.util.Scanner;

public class last_digit {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num = sc.nextInt();
        int lastDigit = num % 10;
        System.out.println("Last digit : " + lastDigit);
    }
}
