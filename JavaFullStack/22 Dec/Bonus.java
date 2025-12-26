import java.util.Scanner;

class Bonus
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Salary");
		int Salary = sc.nextInt();
		System.out.println("Enter Year of service");
		int Year = sc.nextInt();
		
		if(Year > 5){
			System.out.println(Salary*0.05 + Salary);
	}
	else if(Year <= 5){
		System.out.println("Your Salary is: " + Salary);
}
	}
}
