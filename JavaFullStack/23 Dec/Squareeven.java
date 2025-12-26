import java.util.Scanner;

class Squareeven
{
    public static void main(String[] args) 
    {
        int num = 100;
		int prev = 0;
		for(int i = 1;i<=100;i++){
			
			if(i%2 == 0){
			prev = prev + i*i;
        }
		}
		System.out.println(prev);
    }
}
