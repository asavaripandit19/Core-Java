import java.util.Scanner;
public class Employee{
	private int id;
	private String name;
	private float da,hra,tax,basicSalary;
	private float totalSal;
	private static int cnt = 1;

	public int getId(){
		return id;
	}

	public void accpect(){

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Employee Details: ");

		System.out.println("Enter Id: ");
		this.id = sc.nextInt();

		System.out.println("Enter Name: ");
		this.name = sc.nextLine();
		this.name = sc.nextLine();
		 
		System.out.println("Enter Basic Salary: ");
		this.basicSalary = sc.nextFloat();

		System.out.println("Enter DA: ");
		this.da = sc.nextFloat();

		System.out.println("Enter HRA: ");
		this.hra = sc.nextFloat();

		System.out.println("Enter Tax: ");
		this.tax = sc.nextFloat();

		


		this.totalSal = this.basicSalary + ((this.basicSalary*(this.da+this.hra-this.tax))/100);



	
	}


	public void display(){

			System.out.println("-----------Employee Details----------");
			System.out.println("\nEmployee No : "+ cnt +" Details \n");
			cnt++;
			System.out.println("\n ID:            "+this.id);
			System.out.println("\n Name:          "+this.name);
			System.out.println("\n Basic Salary : "+this.basicSalary);
			System.out.println("\n DA:            "+this.da);
			System.out.println("\n Hra:           "+this.hra);
			System.out.println("\n Tax:           "+this.tax);
			System.out.println("\n Total Salary:  "+this.totalSal);
			System.out.println("--------------------------------------");


		}


}