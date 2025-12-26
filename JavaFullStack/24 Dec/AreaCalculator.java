import java.util.Scanner;

class AreaCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Area of Rectangle");
        System.out.println("2. Area of Square");
        System.out.println("3. Area of Circle");
        System.out.println("4. Area of Triangle");

        System.out.print("Enter choice (1-4): ");
        int num = sc.nextInt();

        switch (num) {
            case 1:
                AreaOfRectangle();
                break;
            case 2:
                AreaOfSquare();
                break;
            case 3:
                AreaOfCircle();
                break;
            case 4:
                AreaOfTriangle();
                break;
            default:
                System.out.println("Invalid choice!");
        }
    }

    public static void AreaOfRectangle() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length: ");
        int length = sc.nextInt();
        System.out.print("Enter breadth: ");
        int breadth = sc.nextInt();
        int area = length * breadth;
        System.out.println("Area of Rectangle: " + area);
    }

    public static void AreaOfSquare() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter side: ");
        int side = sc.nextInt();
        int area = side * side;
        System.out.println("Area of Square: " + area);
    }

    public static void AreaOfCircle() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter radius: ");
        double radius = sc.nextDouble();
        double area = Math.PI * radius * radius;
        System.out.println("Area of Circle: " + area);
    }

    public static void AreaOfTriangle() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter base: ");
        int base = sc.nextInt();
        System.out.print("Enter height: ");
        int height = sc.nextInt();
        int area = (int)(0.5 * base * height);
        System.out.println("Area of Triangle: " + area);
    }
}
