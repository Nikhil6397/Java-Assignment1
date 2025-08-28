// Accept marks of 5 subjects Physics, Chemistry, Biology, Mathematics and Computer.Calculate and display percentage and grade according to following
// Percentage >= 90% : Grade A
// Percentage >= 80% : Grade B
// Percentage >= 70% : Grade C
// Percentage >= 60% : Grade D
// Percentage >= 40% : Grade E
// Percentage < 40% : Grade F

import java.util.*;

public class Grade_And_Percentage {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Physics marks: ");
        int Physics = sc.nextInt();
        System.out.print("Enter Chemistry marks: ");
        int Chemistry = sc.nextInt();
        System.out.print("Enter Biology marks: ");
        int Biology = sc.nextInt();
        System.out.print("Enter Mathematics marks: ");
        int Mathematics = sc.nextInt();
        System.out.print("Enter computer marks: ");
        int Computer = sc.nextInt();

        int totalMarks = 500;

        double gainMarks = Physics + Chemistry + Biology + Computer + Mathematics;
        double percentage = (gainMarks / totalMarks) * 100;

        System.out.println("Percentage : " + percentage);

        if (percentage >= 90) {
            System.out.println("Grade A");
        } else {
            if (percentage >= 80) {
                System.out.println("Grade B");
            } else {
                if (percentage >= 70) {
                    System.out.println("Grade C");
                } else {
                    if (percentage >= 60) {
                        System.out.println("Grade D");
                    } else {
                        if (percentage >= 40) {
                            System.out.println("Grade E");
                        } else {
                            System.out.println("Grade F");
                        }
                    }
                }
            }
        }
    }
}
