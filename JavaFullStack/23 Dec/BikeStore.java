import java.util.Scanner;

class BikeStore {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to the Bike Store!");
        System.out.println("1. Kawasaki");
        System.out.println("2. Honda");
        System.out.println("3. BMW");
        System.out.println("4. KTM");

        System.out.print("Enter choice (1-4): ");
        int num = sc.nextInt();

        switch (num) {
            case 1:
                Kawasaki();
                break;
            case 2:
                Honda();
                break;
            case 3:
                BMW();
                break;
            case 4:
                KTM();
                break;
            default:
                System.out.println("Invalid choice!");
        }
    }

    public static void Kawasaki() {
        Scanner sc = new Scanner(System.in);
        System.out.println("\nChoose Kawasaki Model:");
        System.out.println("1. Kawasaki Ninja 300");
        System.out.println("2. Kawasaki Z650");
        System.out.println("3. Kawasaki Ninja ZX-10R");

        System.out.print("Enter choice (1-3): ");
        int num = sc.nextInt();

        switch (num) {
            case 1:
                System.out.println("\n--- Kawasaki Ninja 300 ---");
                System.out.println("Engine: 296cc, Parallel Twin");
                System.out.println("Mileage: ~26 km/l");
                System.out.println("Price: $4,000");
                break;
            case 2:
                System.out.println("\n--- Kawasaki Z650 ---");
                System.out.println("Engine: 649cc, Parallel Twin");
                System.out.println("Mileage: ~22 km/l");
                System.out.println("Price: $8,000");
                break;
            case 3:
                System.out.println("\n--- Kawasaki Ninja ZX-10R ---");
                System.out.println("Engine: 998cc, Inline-4");
                System.out.println("Mileage: ~15 km/l");
                System.out.println("Price: $19,000");
                break;
            default:
                System.out.println("Invalid Kawasaki choice!");
        }
    }

    public static void Honda() {
        Scanner sc = new Scanner(System.in);
        System.out.println("\nChoose Honda Model:");
        System.out.println("1. Honda CBR 650R");
        System.out.println("2. Honda Hornet 2.0");
        System.out.println("3. Honda Africa Twin");

        System.out.print("Enter choice (1-3): ");
        int num = sc.nextInt();

        switch (num) {
            case 1:
                System.out.println("\n--- Honda CBR 650R ---");
                System.out.println("Engine: 649cc, Inline-4");
                System.out.println("Mileage: ~20 km/l");
                System.out.println("Price: $11,000");
                break;
            case 2:
                System.out.println("\n--- Honda Hornet 2.0 ---");
                System.out.println("Engine: 184cc, Single Cylinder");
                System.out.println("Mileage: ~40 km/l");
                System.out.println("Price: $1,700");
                break;
            case 3:
                System.out.println("\n--- Honda Africa Twin ---");
                System.out.println("Engine: 1084cc, Parallel Twin");
                System.out.println("Mileage: ~18 km/l");
                System.out.println("Price: $19,000");
                break;
            default:
                System.out.println("Invalid Honda choice!");
        }
    }

    public static void BMW() {
        Scanner sc = new Scanner(System.in);
        System.out.println("\nChoose BMW Model:");
        System.out.println("1. BMW G 310 R");
        System.out.println("2. BMW S 1000 RR");
        System.out.println("3. BMW R 1250 GS");

        System.out.print("Enter choice (1-3): ");
        int num = sc.nextInt();

        switch (num) {
            case 1:
                System.out.println("\n--- BMW G 310 R ---");
                System.out.println("Engine: 313cc, Single Cylinder");
                System.out.println("Mileage: ~30 km/l");
                System.out.println("Price: $3,500");
                break;
            case 2:
                System.out.println("\n--- BMW S 1000 RR ---");
                System.out.println("Engine: 999cc, Inline-4");
                System.out.println("Mileage: ~12 km/l");
                System.out.println("Price: $24,000");
                break;
            case 3:
                System.out.println("\n--- BMW R 1250 GS ---");
                System.out.println("Engine: 1254cc, Boxer Twin");
                System.out.println("Mileage: ~20 km/l");
                System.out.println("Price: $27,000");
                break;
            default:
                System.out.println("Invalid BMW choice!");
        }
    }

    public static void KTM() {
        Scanner sc = new Scanner(System.in);

        System.out.println("\nChoose KTM Model:");
        System.out.println("1. KTM Duke 390");
        System.out.println("2. KTM RC 390");
        System.out.println("3. KTM Adventure 390");

        System.out.print("Enter choice (1-3): ");
        int num = sc.nextInt();

        switch (num) {
            case 1:
                System.out.println("\n--- KTM Duke 390 ---");
                System.out.println("Engine: 373cc, Single Cylinder");
                System.out.println("Mileage: ~25 km/l");
                System.out.println("Price: $4,500");
                break;
            case 2:
                System.out.println("\n--- KTM RC 390 ---");
                System.out.println("Engine: 373cc, Single Cylinder");
                System.out.println("Mileage: ~24 km/l");
                System.out.println("Price: $4,800");
                break;
            case 3:
                System.out.println("\n--- KTM Adventure 390 ---");
                System.out.println("Engine: 373cc, Single Cylinder");
                System.out.println("Mileage: ~28 km/l");
                System.out.println("Price: $5,200");
                break;
            default:
                System.out.println("Invalid KTM choice!");
        }
    }
}
