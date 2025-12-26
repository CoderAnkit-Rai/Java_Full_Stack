import java.util.Scanner;

class CheckCase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a character:");
        char ch = sc.next().charAt(0);  

        if (Character.isUpperCase(ch)) {
            System.out.println("The character is Uppercase.");
        } else if (Character.isLowerCase(ch)) {
            System.out.println("The character is Lowercase.");
        } else {
            System.out.println("The character is not an alphabet.");
        }
    }
}
