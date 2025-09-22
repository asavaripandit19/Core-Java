import java.util.Scanner;

public class TestStudent{
	public static void main(String[] args){
		int roll;
		String name;
		float marks;

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a Roll Number: ");
		roll = sc.nextInt();
		System.out.println("Enter a Name: ");
		sc.nextLine();
		name = sc.nextLine();
		System.out.println("Enter a Marks: ");
		marks= sc.nextFloat();

		Student s = new Student(roll,name,marks);
		System.out.println(s);
	}
	
}