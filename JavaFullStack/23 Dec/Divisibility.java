import java.util.Scanner;

class Divisibilty 
{
	public static void main(String[] args) 
	{
		
		int num = 100;
		int count = 0;
		
		for(int i = 1;i<=num;i++){
		if(i%7 == 0 || i%10 == 7){
		System.out.println(i);
		count++;
	}
		}
		System.out.println("Count : " + count);
}
}