import java.util.Scanner;

public class TestStudentArray{

	public static void main(String args[]){

		Scanner sc = new Scanner(System.in);
		int n;

		System.out.println("Enter array Size: ");
		n = sc.nextInt();
		
		Student s[] = new Student[n];	//Declaration of array
	
		for(int i=0; i<s.length; i++){ 	// for accept

			System.out.println("Enter Student Deatils: "+(i+1));
			System.out.println("Enter a Roll Number: ");
			int roll = sc.nextInt();
			System.out.println("Enter a Name: ");
			sc.nextLine();
			String name = sc.nextLine();
			System.out.println("Enter a marks: ");
			float marks = sc.nextFloat();
			
			s[i] = new Student(roll, name, marks);
		
		}
		for(Student x: s)		//display 
			System.out.println(x);
	}
}