import java.util.Scanner;


class Day 
{
	public static void main(String[] args) 
	{	
		Scanner sc = new Scanner(System.in);
		String day = sc.nextLine();
		if(day.equalsIgnoreCase("Monday")){
			System.out.println("Biryani");
	}
else if(day.equalsIgnoreCase("Tuesday") ){
		System.out.println("Burger");
}
else if(day.equalsIgnoreCase("Wednesday") ){
		System.out.println("Samosa");
}
else if(day.equalsIgnoreCase("Thursday") ){
		System.out.println("Pizza");
}
else if(day.equalsIgnoreCase("Friday") ){
		System.out.println("Momo");
}
else if(day.equalsIgnoreCase("Saturday") ){
		System.out.println("Bread Pakoda");
}
else if(day.equalsIgnoreCase("Sunday") ){
		System.out.println("Chowmin");
}
else{
	System.out.println("Enter valid input");
}
	}
}