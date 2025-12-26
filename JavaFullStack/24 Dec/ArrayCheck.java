import java.util.Scanner;

class ArrayCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements in first array: ");
        int n = sc.nextInt();
        int[] arr1 = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr1[i] = sc.nextInt();
        }

        System.out.print("Enter number of elements in second array: ");
        int m = sc.nextInt();
        int[] arr2 = new int[m];
        System.out.println("Enter " + m + " elements:");
        for (int i = 0; i < m; i++) {
            arr2[i] = sc.nextInt();
        }
		
		boolean allPresent = true;
        for(int i = 0; i < arr1.length - 1;i++){
			boolean found = false;
			for(int j = 0;j < arr2.length - 1;j++){
				if(arr1[i] == arr2[j]){
					found = true;
					break;
					
    }
			}
			if(!found){
				allPresent = false;
				break;
		}
		
	}
	
	if(allPresent){
		System.out.println("Array1 is present in Array2");
}
else{
	System.out.println("Array1 is not present in Array2");

}
	}
}