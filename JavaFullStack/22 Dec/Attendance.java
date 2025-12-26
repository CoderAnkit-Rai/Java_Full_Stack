import java.util.Scanner;

class Attendance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter Total classes");
        int num1 = sc.nextInt();
        
        System.out.println("Enter Classes Attended");
        int num2 = sc.nextInt();
        
        double percentage = ((double) num2 / num1) * 100;
        
        if (percentage >= 75) {
            System.out.println("You are allowed to give exam");
        } else {
            System.out.println("You are not allowed to give exam");
        }
    }
}
