import java.util.Scanner;
public class ArrayAcceptDisplay{
	public static void main(String[] args){
		
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter an array Size: ");
		int n = sc.nextInt();

		int a[] = new int[n];
		System.out.println("Enter an array elements: ");
		for(int i= 0; i<n; i++)
			a[i]=sc.nextInt();

		System.out.println("Given elements are: \n");
		for(int x : a)
			System.out.println(x);

		
		

	
	}
		
}