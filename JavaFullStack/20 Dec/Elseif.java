import java.util.Scanner;

class NestedIfExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String Degree = sc.nextLine();
        String Domain = sc.nextLine();
        String Knowledge = sc.nextLine();

        if (Degree.equalsIgnoreCase("Btech")) {
            if (Domain.equalsIgnoreCase("IT")) {
                if (Knowledge.equalsIgnoreCase("Java")) {
                    System.out.println("You will get the job");
                } else {
                    System.out.println("You are not eligible for job");
                }
            } else {
                System.out.println("You are not eligible for job");
            }
        } else {
            System.out.println("You are not eligible for job");
        }
    }
}
