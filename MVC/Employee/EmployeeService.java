
import java.util.Scanner;
import java.util.Arrays;

public class EmployeeService{

	public Employee  accept(){
	
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Employee Deatils: ");
		System.out.println("Enter ID: ");
		int id = sc.nextInt();

		System.out.println("Enter Name: ");
		sc.nextLine(); 				// clears the old Enter key that is stuck in memory.
		String name = sc.nextLine(); 		//can properly read the name you type
		
		System.out.println("Enter Basic Salary: ");
		float basicSalary = sc.nextFloat();
		System.out.println("DA(%): ");
		float da = sc.nextFloat();
		System.out.println("HRA(%): ");
		float hra = sc.nextFloat();
		System.out.println("Tax(%): ");
		float tax = sc.nextFloat();


		float totalSalary = basicSalary + ((basicSalary *(da + hra - tax ))/100);


		Employee emp = new Employee();		// this is like opening a new empty employee file 

		emp.setBasicSalary(basicSalary);	// fill the data using setters 
		emp.setId(id);
		emp.setName(name);
		emp.setDa(da);
		emp.setHra(hra);
		emp.setTax(tax);
		emp.setTotalSalary(totalSalary);

		return emp; 		//retrun all filled employee object back to caller 
	}


	public void display(Employee ...emp){ 	// this method is used to accept any number of employee
		for(Employee x: emp)
			System.out.println(x);
	}

	public Employee searchById(Employee[] emp,int id){ 	// method gives back to Employee object that's why we use Employee data type
		for(Employee x: emp){
			if(x.getId() == id)
				return x;
		}
		return null;
	}

	public void searchByName(Employee[] emp, String name) {
		boolean flag = false;

		for(Employee x: emp){
			if (x.getName().toLowerCase().contains(name.toLowerCase())) {
				System.out.println(x);
				flag = true;
			}
		}
		if(!flag)
			System.out.println("NOT FOUND!");
   	}

	public void maxByTotalSalary(Employee emp[]){
		float max = emp[0].getTotalSalary(); 	// assume that 1 employee salary is maximum and store in max 

		for(Employee x: emp){ 			// find max salary among employees
			if(max < x.getTotalSalary())
				max =x.getTotalSalary();
		}
		for(Employee x: emp){			 //display max salary employee
			if(max == x.getTotalSalary())
				display(x);
			
		}
	}
	
	public void sort(Employee emp[]){
		int n = emp.length;

		for(int i=0;i<n-1;i++){
			for(int j = 0 ; j<n-i-1; j++){
				if(emp[j].getTotalSalary() < emp[j+1].getTotalSalary()){
					Employee temp = emp[j];
					emp[j] = emp[j+1];
					emp[j+1] = temp;
				}
			}
		}
			
	}
	
}