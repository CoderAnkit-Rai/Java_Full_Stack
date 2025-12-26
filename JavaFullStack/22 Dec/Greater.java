import java.util.Scanner;

class Greater 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		int num1 = sc.nextInt();
		int num2 = sc.nextInt();
		
		if(num1 > num2){
			System.out.println("Num1 is greater");
	}
	else if(num2 > num1){
		System.out.println("Num2 is greater");
}
	}
}
