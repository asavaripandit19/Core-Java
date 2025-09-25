import java.util.Scanner;
import java.util.ArrayList;

public class TestStudentOprations{

	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		Student result;
		float marks;
		int cnt;
		var s = new ArrayList<Student>(); // create array
		StudentServices ss = new StudentServices();

			while(true){
				System.out.println("""

				1.  Add Student
				2.  Display
				3.  Search by Roll
				4.  Search by Name	
				5.  Sort by Marks
				6.  Sort by Roll
				7.  Topper Students
				8.  Fail Students
				9.  Count of Pass Students
				10. Count of Fail Students
				11. Delete
				12. Update
				13. EXIT

				Enter a choice :

			""");
			int ch = sc.nextInt();

			switch(ch){
				case 1:
					s.add(ss.add());
					break;
				case 2:
					ss.display(s);
					break;
				case 3:
					System.out.println("Search by Roll number: ");
					int roll = sc.nextInt();
					result=ss.search(s,roll);
					
					if(result==null)
						System.out.println("NOT FOUND!");
					else
						System.out.println(result);
					break;
				case 4:
					System.out.println("Search by Name: ");
					String name = sc.next();
					result=ss.search(s,name);
					
					if(result==null)
						System.out.println("NOT FOUND!");
					else
						System.out.println(result);
					break;
				case 5:
					ss.sortByMarks(s);
					ss.display(s);
					break;
				case 6:
					ss.sortByRoll(s);
					ss.display(s);
					break;
				case 7:
					ss.display(ss.topperStudents(s));
					break;
				case 8:
					ss.display(ss.failStudents(s));
					break;

				case 9: 
					 cnt=ss.countOfPassStudents(s);
					if(cnt<=0)
						System.out.println("NONE STUDENTS ARE PASSED!");
					else
						System.out.println("Count of Pass Students: "+cnt);
					break;
				case 10:
					 cnt=ss.countOfFailStudents(s);
					if(cnt<=0)
						System.out.println("NONE STUDENTS ARE FAILED!");
					else
						System.out.println("Count of Fail Students: "+cnt);
					break;
				case 11:
					System.out.println("Enter a Roll Number : ");
					roll = sc.nextInt();
					result = ss.search(s, roll);
					if(result == null)
						System.out.println("NOT FOUND !!");
					else
						ss.delete(s,result);
					break;
				case 12:
					System.out.println("Enter a Roll Number : ");
					roll = sc.nextInt();
					result = ss.search(s, roll);
					if(result == null)
						System.out.println("NOT FOUND !!");
					else {
						int loc = s.indexOf(result);
						System.out.println("""
							1. Name
							2. Marks
							Enter a Choice : 
							""");
						ch = sc.nextInt();

					switch (ch) {
						case 1:
							System.out.println("Enter a Name : ");
							name = sc.next();
							s.get(loc).setName(name);
							break;
						case 2:
							System.out.println("Enter a Marks : ");
							marks = sc.nextFloat();
							s.get(loc).setMarks(marks);
							break;
						default:
							System.out.println("INVALID CHOICE !!");
						}
					}
					break;
				case 13:
					System.exit(0);
					break;

				default : System.out.println("INVALID CHOICE!");
					break;
			}
		}
	}
}