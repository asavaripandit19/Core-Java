// Logic to create a new account 
import java.util.Scanner;

public class AccountService{
	
	private static int accno = 1010001;

	public void accept(Account acc[], int n){ //Takes array of account objects and an index n
		float balance;
		String mob;
		flaot amt;
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter account Details: ");
		System.out.println("Account Holder Name: ");
		String name = sc.nextLine();
		
		
		while(true){
	
			System.out.println("Opening Balance: ");
			balance = sc.nextFloat();

				if(!(balance >= Account.minBalance && balance <= Account.limit))
					System.out.println("INVALID BALANCE! \n BALANCE must be more than 5000 and less than 2 Lakhs");
				else
					break;

		}
		while(true){// while loop for take valide mobile number

			System.out.println("Mobile Number: ");
			mob=sc.next();
				
				if(mob.length()==10){
					Boolean flag = true;

						for(int i=0; i<mob.length();i++){
							if(!Character.isDigit(mob.charAt(i))){
								System.out.println("INVALID MOBILE NUMBER!!");
								flag = false;
								break;
							}
							
						}
						if(flag)
							break;
				}
			System.out.println("INVALID MOBILE NUMBER");
		}

		
		System.out.println("Address: ");
		String address = sc.nextLine();
		

		
		Account temp = new Account();
		temp.setAccNo(accno++);
		temp.setAddress(address);
		temp.setBalance(balance);
		temp.setMob(mob);
		temp.setHolderName(name);
		acc[n]=temp;	// store in array at index n
		
	}

	
	public void display(Account[] account,int n,int accno){
		for(int i=0;i<n;i++){
			System.out.println(account[i])
		}
	}
		

	public int search(Account account[],int n, int accno){
		if(loc==-1)
			return 2;
			if(account[loc].getBalance()-amt)>Account.minBalance
				return 3;
	}

	
}