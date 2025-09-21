// array of objects

import java.util.Scanner;
public class TestEmployee{

public static void main(String[] args){

	Scanner sc = new Scanner(System.in);

	System.out.println("Enter Size of Array: ");
	int n = sc.nextInt();

	Employee[] employee = new Employee[n];// declaration of array

		for(int i=0;i<employee.length;i++){
			employee[i]=new Employee(); // object creation
			employee[i].accpect();
			
		}
		System.out.println("Enter a ID for Search : ");
		int id = sc.nextInt();
		boolean flag = false;
		for(Employee x : employee){
			if(x.getId() == id){
				x.display();
				flag=true;
				break;
			}
		}
		if(!flag)
			System.out.println("Not Found");

		/*for(int i=0;i<n;i++){
			employee[i].display();	
		}*/
	
		
	}
}