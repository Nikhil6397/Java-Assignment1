// Declare a char type variable and assign a character to that variable and check whether it is vowel or consonant

public class vowel_consonant {
    public static void main(String[] args) {
        char var = 'i';
        if (var == 'a' || var == 'e' || var == 'i' || var == 'o' || var == 'u' || var == 'A' || var == 'E' || var == 'I'
                || var == 'O' || var == 'U') {
            System.out.println("consonant");
        } else {
            System.out.println("vowel");
        }
    }
}