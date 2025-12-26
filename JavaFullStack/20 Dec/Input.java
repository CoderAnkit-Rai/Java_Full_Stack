import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

		int age = sc.next(); 
        String name = sc.nextLine(); 
             

        System.out.println("My name is " + name + " and My age is " + age);

        sc.close();
    }
}
