import java.util.Scanner;

class Pattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Size");
        int size = sc.nextInt();
		
		int count = 0;
        for (int i = 1; i <= size; i++) {
            for (int j = 0; j < i; j++) {
                char ch = (char) ('l' + count);
                System.out.print(ch + " ");
				count++;
            }
            System.out.println();
        }
    }
}
