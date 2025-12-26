import java.util.Scanner;

class Divisble 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		int a = sc.nextInt();
		
		if(a%5 == 0 && a%11 == 0){
			System.out.println("Divisble by 5 & 11");
	}
	else{
		System.out.println("Not Divisble by 5 & 11");
}
	}
}
