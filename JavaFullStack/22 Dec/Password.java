import java.util.Scanner;

class Password {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String correctPass = "Ankit";  
        int attempts = 0;              
        boolean opened = false;        

        do {
            System.out.println("Enter Password:");
            String pass = sc.next();   

            if (pass.equals(correctPass)) {
                System.out.println("Device opened");
                opened = true;
                break;                 
            } else {
                System.out.println("Wrong password!");
            }

            attempts++;
        } while (attempts < 3);

        if (!opened) {
            System.out.println("All attempts finished. Device locked.");
        }
    }
}
