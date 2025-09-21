import java.util.Scanner;

public class TestStudent{
	public static void main(String[] args){

		Student student = new Student();
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Student Details: ");
		System.out.println("Roll Number: ");
		student.roll = sc.nextInt();

		System.out.println("Name: ");
		//student.name = sc.next();
		student.name = sc.nextLine();
		student.name = sc.nextLine();

		System.out.println("Division: ");
		student.div = sc.next().charAt(0);

		System.out.println("Marks: ");
		student.marks = sc.nextFloat();

		System.out.println("\n Given Data is : \n");
		System.out.println("\n Roll Number:   "+student.roll);
		System.out.println("\n Name:          "+student.name);
		System.out.println("\n Division:      "+student.div);
		System.out.println("\n Marks:         "+student.marks);

	}
}