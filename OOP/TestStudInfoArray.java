import java.util.Scanner;

public class TestStudInfoArray{

	public static void main(String[] args){
		int roll;
		String name;
		float marks;
		Boolean flag;

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a Array Size: ");
		int n =sc.nextInt();

		StudInfo s[] = new StudInfo[n];

		for(int i = 0; i< s.length; i++){
			s[i] = new StudInfo();
			
			System.out.println("Enter a Roll NUmber: ");
			roll=sc.nextInt();

			System.out.println("Enter a Name: ");
			name=sc.nextLine();
			name=sc.nextLine();

			System.out.println("Enter marks: ");
			marks = sc.nextFloat();

			s[i].setMarks(marks);
			s[i].setName(name);
			s[i].setRoll(roll);

		}


		while(true){
			System.out.println("""
				1.Search by Roll Number
				2.Search by Name
				3.Max by marks
				4.Exit
				Enter a Choice: 
			""");

			int ch = sc.nextInt();

			if(ch == 4)
				System.exit(0);

			switch(ch){

				case 1-> {
					System.out.println("Search a Roll Number: ");
					roll=sc.nextInt();

					flag=true;
					for(StudInfo x : s){
						if(x.getRoll()==roll){
							x.display();
							flag = false;		
							break;
						}
					}
				
				if(flag)
					System.out.println("Not Found!!");
				}

				case 2->{
										 
					System.out.println("Search a Name: ");
					name=sc.next();

					flag=true;
					for(StudInfo x : s){
						if(x.getName().toLowerCase().contains(name.toLowerCase())){
							x.display();
							flag = false;		
							
						}
					}
				
				if(flag)
					System.out.println("Not Found!!");

				}

				case 3->{
					float max = s[0].getMarks();
					for(StudInfo x : s){
						if(max < x.getMarks())
							max = x.getMarks();
					}
					for(StudInfo x : s){
						if(max == x.getMarks())
							x.display();

					}
				}

				default -> System.out.println("INVALID CHOICE");
			}

		}
	}
}