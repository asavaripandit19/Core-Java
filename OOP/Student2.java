import java.util.Scanner;

public class Student2{

		int roll;
		String name;
		char div;
		float marks;


		public void accpect(){
			
		Scanner sc = new Scanner(System.in);
			
	       		
		System.out.println("Enter Student Details: ");
		System.out.println("Roll Number: ");
		this.roll = sc.nextInt();

		System.out.println("Name: ");
		//this.name = sc.next();
		this.name = sc.nextLine();
		this.name = sc.nextLine();

		System.out.println("Division: ");
		this.div = sc.next().charAt(0);

		System.out.println("Marks: ");
		this.marks = sc.nextFloat();
				
		}

		public void display(){
			System.out.println("\n Roll Number:   "+this.roll);
			System.out.println("\n Name:          "+this.name);
			System.out.println("\n Division:      "+this.div);
			System.out.println("\n Marks:         "+this.marks);


		}
			

		

		
}