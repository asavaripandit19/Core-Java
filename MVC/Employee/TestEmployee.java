import java.util.Scanner;

public class TestEmployee{

	public static void main(String[] args){
		int id;
		String name;
		Employee result;
		
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a N: ");
		int n = sc.nextInt();

		Employee employee[] = new Employee[n];
		EmployeeService es = new EmployeeService();

		for(int i = 0; i < employee.length; i++  ){
			employee[i]=es.accept(); // call accept() to get a new Employee object filled with user input.
		}


		while(true){
			System.out.println("""

				1. Display
				2. Search By ID
				3. Search By Name
				4. Max By Total Salary
				5. Sort By Total Salary
				6. EXIT

				Enter your Choice: 

			""");

			int ch = sc.nextInt();


			switch(ch){
				case 1: es.display(employee);
					break;
				case 2: System.out.println("Enter a ID: ");
					id = sc.nextInt();
					result =es.searchById(employee, id);
					if(result == null)
						System.out.println("NOT FOUND!!");
					else
						es.display(result);
					break;
				case 3: System.out.println("Enter a Name: ");
					sc.nextLine();
				        name= sc.nextLine();
					es.searchByName(employee, name);
					break;

				case 4: es.maxByTotalSalary(employee);
					break;
				case 5:
					es.sort(employee);
					es.display(employee);
					break;
				case 6:
					System.exit(0);

				default : System.out.println("INVALID CHOICE!!");
					break;


			}

		}

		
	}

}