import java.util.Scanner;

class Discount
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter no. of T shirt");
		float num1 = sc.nextFloat();
		
		if(num1 > 5){
			System.out.println(num1*200*0.9);
	}
	else if(num1 <= 5){
		System.out.println(num1*200);
}
	}
}
