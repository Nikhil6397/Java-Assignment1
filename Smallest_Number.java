// Accept four numbers from user and display smallest number

import java.util.Scanner;

public class Smallest_Number {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter First Number: ");
        int first = sc.nextInt();
        System.out.print("Enter Second Number: ");
        int second = sc.nextInt();
        System.out.print("Enter Third Number: ");
        int third = sc.nextInt();
        System.out.print("Enter Fourth Number: ");
        int fourth = sc.nextInt();

        if (first < second && first < third && first < fourth) {
            System.out.println("First is smallest");
        } else {
            if (second < third && second < fourth) {
                System.out.println("second is smallest");
            } else {
                if (third < fourth) {
                    System.out.println("third is smallest");
                } else {
                    System.out.println("fourth is smallest");
                }
            }
        }
    }
}
