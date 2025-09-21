import java.util.Scanner;

public class TestTeacher{
	
	public static void main(String[] args){

		int id;
		String name;
		String dept;
		float sal;
		int whrs;
		int lec;
		String sub;

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter ID: ");
		id = sc.nextInt();
		System.out.println("Enter Name: ");
		name = sc.next();
		System.out.println("Enter Department: ");
		dept = sc.next();
		System.out.println("Enter Salary: ");
		sal = sc.nextFloat();
		System.out.println("Enter Working Hour: ");
		whrs = sc.nextInt();
		System.out.println("Enter no. of Lecture: ");
		lec = sc.nextInt();
		System.out.println("Enter Subject: ");
		sub = sc.next();

		Teacher t = new Teacher();
		t.setId(id);
		t.setName(name);
		t.setDept(dept);
		t.setSal(sal);
		t.setWHrs(whrs);
		t.setLec(lec);
		t.setSub(sub);

		t.display();
		
	}
}
