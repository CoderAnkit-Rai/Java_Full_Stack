import java.util.Scanner;

class Sumnumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum = 0;   
        int num; 
		int count = 0;

        do {
            System.out.println("Enter a number (negative or 0 to stop):");
            num = sc.nextInt();
			
            sum = sum + num;  
            
			count++;

        } while (sum < 100);

        System.out.println("Sum of all  numbers entered: " + sum);
		System.out.println("count: " + count);
		
    }
}
