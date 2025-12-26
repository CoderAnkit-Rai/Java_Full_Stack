import java.util.Scanner;

class Place {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter age");
        int Age = sc.nextInt();
        sc.nextLine(); 
        
        System.out.println("Enter Sex (M/F)");
        String Sex = sc.nextLine(); 
        
        System.out.println("Enter Marital Status");
        String Status = sc.nextLine();
        
        if (Sex.equalsIgnoreCase("F")) {
            System.out.println("You are allowed to work in urban areas");
        } else if (Sex.equalsIgnoreCase("M") && Age >= 20 && Age <= 40) {
            System.out.println("You are allowed to work anywhere");
        } else if (Sex.equalsIgnoreCase("M") && Age > 40 && Age <= 60) {
            System.out.println("You are allowed to work in urban areas");
        } else {
            System.out.println("Error: Invalid input or age range");
        }
    }
}
