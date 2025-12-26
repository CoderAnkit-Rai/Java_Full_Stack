import java.util.Scanner;

class Power {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String key;
        do {
            System.out.println("Enter a number:");
            int num1 = sc.nextInt();
			int num2 = sc.nextInt();
			int num3 = 1;
			for(int i = 1;i<=num2;i++){
				num3 = num3*num1;
			
			}
			System.out.println("num2 to the power of num1 " + num3);
            System.out.println("Press Y/y to continue or any other key to exit:");
            key = sc.next();
        } while (key.equalsIgnoreCase("Y"));
        System.out.println("Program terminated.");
    }
}
