import java.util.Scanner;

class Uppercase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String name = sc.nextLine();

        if (name.equals(name.toUpperCase())) {
            System.out.println("Upper case");
        } else {
            System.out.println("Not upper case");
        }
    }
}
