import java.util.Scanner;

class ArrayPalindrome2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        sc.nextLine();
        String[] arr = new String[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextLine();
        }
        boolean isPalindrome = true;
        for (int i = 0; i < n / 2; i++) {
            if (!arr[i].equals(arr[n - 1 - i])) {
                isPalindrome = false;
                break;
            }
        }
        if (isPalindrome) {
            System.out.println("Array is Palindrome");
        } else {
            System.out.println("Array is Not Palindrome");
        }
    }
}
