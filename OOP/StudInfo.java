public class StudInfo{
	private int roll;
	private String name;
	private float marks;

	public void setRoll(int roll){
		this.roll = roll;
	}

	public void setName(String name){
		this.name = name;
	}
	
	public void setMarks(float marks){
		this.marks = marks;
	}

	public int getRoll(){
		return roll;
	}

	public String getName(){
		return name;
	}
	
	public float getMarks(){
		return marks;
	}


	public void display(){
		System.out.println("\n Roll Number  :"+roll);
		System.out.println(" Name        :"+name);
		System.out.println(" Marks       :"+marks);

	}
	
}