import java.util.Scanner;


class Ifelse 
{
	public static void main(String[] args) 
	{	
		Scanner sc = new Scanner(System.in);
		int Age = sc.nextInt();
		if(Age > 20){
			System.out.println("He can drive car");
	}
	else if(Age > 18 && Age < 20){
		System.out.println("He can ride bike");
}
else if(Age > 16 && Age < 18){
	System.out.println("He can ride Scooty");
}
	}
}
