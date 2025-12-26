import java.util.Scanner;

class ArrayIdentical {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements in first array: ");
        int n = sc.nextInt();
        int[] arr1 = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr1[i] = sc.nextInt();
        }

        System.out.print("Enter number of elements in second array: ");
        int m = sc.nextInt();
        int[] arr2 = new int[m];
        System.out.println("Enter " + m + " elements:");
        for (int i = 0; i < m; i++) {
            arr2[i] = sc.nextInt();
        }

        boolean identical = true;
        if (n != m) {
            identical = false;
        } else {
            for (int i = 0; i < n; i++) {
                if (arr1[i] != arr2[i]) {
                    identical = false;
                    break;
                }
            }
        }

        if (identical) {
            System.out.println("Arrays are Identical");
        } else {
            System.out.println("Arrays are Not Identical");
        }
    }
}
