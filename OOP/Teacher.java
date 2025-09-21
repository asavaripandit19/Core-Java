public class Teacher{
	private int id;
	private String name;
	private String dept;
	private float sal;
	private int whrs;
	private int lec;
	private String sub;

	//Set
	public void setId(int id){
		this.id = id;
	}
	public void setName(String name){
		this.name = name;
	}
	public void setDept(String dept){
		this.dept = dept;
	}
	public void setSal(float sal){
		this.sal=sal;
	}
	public void setWHrs(int whrs){
		this.whrs = whrs;
	}
	public void setLec(int lec){
		this.lec=lec;
	}
	public void setSub(String sub){
		this.sub = sub;
	}
	
	//Get
	public int getId(){
		return id;
	}
	public String getName(){
		return name;
	}
	public String getDept(){
		return dept;
	}
	public float getSal(){
		return sal;
	}
	public int setWHrs(){
		return whrs;
	}
	public int getLec(){
		return lec;
	}
	public String sub(){
		return sub;
	}

	public void display(){
 		System.out.println("\nID            :"+id);
		System.out.println("Name          :"+name);
		System.out.println("Department    :"+dept);
		System.out.println("Salary        :"+sal);
		System.out.println("Working Hour  :"+whrs);
		System.out.println("No.of Lectures:"+lec);
		System.out.println("Subject       :"+sub);
	}
}