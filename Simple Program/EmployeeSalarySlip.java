import java.util.Scanner;

public class EmployeeSalarySlip{
	public static void main(String[] args){
	int id;
	float BasicSalary,tax,hra,da,totalSalary;
	String name;
	
	Scanner sc = new Scanner(System.in);
	
	System.out.println("Enter Employee Details: " );
	System.out.println("ID: ");
	id = sc.nextInt();
	
	System.out.println("Name: ");
	name = sc.nextLine();
	name = sc.nextLine();

	System.out.println("Basic Salary: ");
	BasicSalary = sc.nextFloat();

	System.out.println("DA: ");
	da = sc.nextFloat();

	System.out.println("HRA: ");
	hra = sc.nextFloat();

	System.out.println("Tax: ");
	tax = sc.nextFloat();

	totalSalary = BasicSalary + ((BasicSalary *(da+hra-tax))/100);
	System.out.println("Total Salary: "+totalSalary );



	
	
		
	}
}