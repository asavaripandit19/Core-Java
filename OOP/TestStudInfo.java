import java.util.Scanner;

public class TestStudInfo{

	public static void main(String[] args){
		int roll;
		String name;
		float marks;

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter student Details: ");
		System.out.println("Roll Number: ");
		roll = sc.nextInt();
		System.out.println("Name: ");
		name = sc.next();
		System.out.println("Marks: ");
		marks = sc.nextFloat();


		StudInfo s = new StudInfo();
		s.setRoll(roll);
		s.setName(name);
		s.setMarks(marks);	


		s.display();	
		
	}
}