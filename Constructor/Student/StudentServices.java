import java.util.Scanner;
import java.util.*;

public class StudentServices{
	
	Scanner sc = new Scanner(System.in);

	private static int start_roll=111;
	private List<Integer> rollNumber = new ArrayList<Integer>();

	Student result;

	public Student add(){
		System.out.println("Enter a name: ");
		String name = sc.next();
		System.out.println("Enter marks: ");
		float marks = sc.nextFloat();

		if(rollNumber.size()!=0) {
			Collections.sort(rollNumber);
			Integer roll = rollNumber.get(0);
			rollNumber.remove(roll);
			return new Student(roll, name, marks);
		}
		
		return new Student(start_roll++, name, marks);

	}

	public void display(List<Student> s){
		for(Student x:s)// rule - iterable collection
			System.out.println(x);
	}
	
	public Student search(ArrayList<Student> s,int roll){
		result = null;
		for(Student x:s){
			if(x.getRoll()==roll){
				result = x;
				break;
			}
		}
		return result;
	}

	public Student search(ArrayList<Student> s,String name){
		result = null;
		for(Student x:s){
			if(x.getName().equalsIgnoreCase(name)){
				result = x;
				break;
			}
		}
		return result;
	}

	public void sortByRoll(ArrayList<Student> s){
		
		s.sort(new Comparator<Student>(){
			@Override
			public int compare(Student o1, Student o2){
				 return (o1.getRoll() == o2.getRoll()) ? 0 : 
                   			(o1.getRoll() < o2.getRoll() ? -1 : 1);
			}
		});
	}
	public void sortByMarks(ArrayList<Student> s){
		
		s.sort(new Comparator<Student>(){
			@Override
			public int compare(Student o1, Student o2){
				return (o1.getMarks() == o2.getMarks()) ? 0 : 
                 			(o1.getMarks() > o2.getMarks() ? -1 : 1);
			}
		});
	}


	public int countOfPassStudents(ArrayList<Student> s){
		int cnt = 0;
		for(Student x:s){
			if(x.getMarks()>=35){
				cnt++;							
			}
		}
		return cnt;
		
	}

	public int countOfFailStudents(ArrayList<Student> s){
		int cnt = 0;
		for(Student x:s){
			if(x.getMarks()<35){
				cnt++;							
			}
		}
		return cnt;
	}

	public List<Student> topperStudents(List<Student> s){
		
		var top = new ArrayList<Student>();
		float maxMarks = s.get(0).getMarks();

		for(Student x: s){
			if(x.getMarks()>maxMarks)
				maxMarks =x.getMarks();
			
		}
		for(Student x: s){
			if(x.getMarks()==maxMarks)
				top.add(x);

		}
		return top;
	}

	public List<Student> failStudents(List<Student> s){
		
		var fail = new ArrayList<Student>();
		float maxMarks = s.get(0).getMarks();

		for(Student x: s){
			if(x.getMarks()<35)
				fail.add(x);
			
		}
		return fail;
	}

	public void delete(ArrayList<Student> s, Student result) {
		rollNumber.add(result.getRoll());
		s.remove(result);
		if(s.size()==0) {
			start_roll=111;
			rollNumber.clear();
		}
	}

	

	

}