// Accept basic salary of an employee from user and display gross salary of that employee according to given condition
// Basic Salary <= 10000 : HRA = 20%, DA = 80%
// Basic Salary <= 20000 : HRA = 25%, DA = 90%
// Basic Salary > 20000 : HRA = 30%, DA = 95%
// Gross salary will be basic salary+basic salary*percentage of hra+basic salary*percentage of da

import java.util.Scanner;

public class Gross_Salary {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter basic salary : ");
        double Basic_salary = sc.nextInt();
        double HRA;
        double DA;
        double Gross_Salary;
        if (Basic_salary <= 10000) {
            HRA = Basic_salary * .20;
            DA = Basic_salary * .80;
        } else {
            if (Basic_salary <= 20000) {
                HRA = Basic_salary * .25;
                DA = Basic_salary * .90;
            } else {
                HRA = Basic_salary * .30;
                DA = Basic_salary * .95;
            }
        }
        Gross_Salary = Basic_salary + HRA + DA;
        System.out.println("Gross Salary : " + Gross_Salary);
    }
}
