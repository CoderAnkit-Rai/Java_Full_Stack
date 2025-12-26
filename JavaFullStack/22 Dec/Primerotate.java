import java.util.Scanner;

class Primerotate {
    static boolean isPrime(int num) {
        if (num <= 1) return false;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = sc.nextInt();

        String s = String.valueOf(num);
        int len = s.length();

        System.out.println("Checking rotations of " + num + ":");

        String rotated = s;
        for (int i = 0; i < len; i++) {
            int rotatedNum = Integer.parseInt(rotated);

            if (isPrime(rotatedNum)) {
                System.out.println(rotatedNum + " is Prime");
            } else {
                System.out.println(rotatedNum + " is Not Prime");
            }
            rotated = rotated.substring(1) + rotated.charAt(0);
        }
    }
}
