import java.util.Scanner;

class Calculator 
{
    public static void main(String[] args) 
    {   
        Scanner sc = new Scanner(System.in);

		System.out.println("1. Add");
        System.out.println("2. Sub");
        System.out.println("3. Mul");
        System.out.println("4. Div");
        System.out.println("5. Rem");
        System.out.println("6. Disc");
		
        System.out.println("Enter choice (1-6):");
        int num = sc.nextInt();

        System.out.println("Enter first number:");
        int a = sc.nextInt();

        System.out.println("Enter second number:");
        int b = sc.nextInt();

        

        switch(num){
            case 1 :
                add(a,b);
                break;
            case 2 :
                sub(a,b);
                break;
            case 3 :
                mul(a,b);
                break;
            case 4 :
                div(a,b);
                break;
            case 5 :
                rem(a,b);
                break;
            case 6 :
                disc(a,b);
                break;
            default:
                System.out.println("Invalid choice!");
        }
    }

    public static void add(int a,int b){
        int add = a + b;
        System.out.println("Result: " + add);
    }

    public static void sub(int a,int b){
        int sub = a - b;
        System.out.println("Result: " + sub);
    }

    public static void mul(int a,int b){
        int mul = a * b;
        System.out.println("Result: " + mul);
    }

    public static void div(int a,int b){
        if(b != 0){
            int div = a / b;
            System.out.println("Result: " + div);
        } else {
            System.out.println("Error: Division by zero!");
        }
    }

    public static void rem(int a,int b){
        int rem = a % b;
        System.out.println("Result: " + rem);
    }

    public static void disc(int a,int b){
        int disc = a - (a * b / 100); 
        System.out.println("Result: " + disc);
    }
}
