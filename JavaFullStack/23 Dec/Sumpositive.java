import java.util.Scanner;

class Sumpositive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum = 0;   
        int num;      

        do {
            System.out.println("Enter a number (negative or 0 to stop):");
            num = sc.nextInt();

            if (num > 0) {
                sum = sum + num;  
            }

        } while (num > 0);

        System.out.println("Sum of all positive numbers entered: " + sum);
    }
}
