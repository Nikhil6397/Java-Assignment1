// Accept a number from user and perform the following conditional actions:
// If number is odd, print Weird 
// If number is even and in the inclusive range of 2 to 5, print Not Weird
// If number is even and in the inclusive range of 6 to 20, print Weird
// If number is even and greater than 20, print Not Weird
// 4)Declare a char type variable and assign a character to that variable and check whether it is vowel or consonant

import java.util.*;

public class Conditional_Actions {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num % 2 != 0) {
            System.out.println("Number is odd");
        } else {
            if (num >= 2 && num <= 5) {
                System.out.println("Not Wierd");
            } else {
                if (num <= 20) {
                    System.out.println("Wierd");
                } else {
                    System.out.println("Not wierd");
                }
            }
        }
    }
}
