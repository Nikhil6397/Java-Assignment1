// Declare a char type variable and assign a character to that variable check whether it is alphabet, digit or special character(symbols)

public class Check_Alphabet {
    public static void main(String[] args) {
        char var = '1';
        if ((int) var >= 65 && (int) var <= 90 || (int) var >= 97 && (int) var <= 122) {
            System.out.println("Alphabet");
        } else {
            if ((int) var >= 48 && (int) var <= 57) {
                System.out.println("digits");
            } else {
                System.out.println("Special characters");
            }
        }
    }
}
