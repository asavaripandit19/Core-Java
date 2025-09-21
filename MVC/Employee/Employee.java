public class Employee{
	
	private int id;
	private String name;
	private float basicSalary,da,hra,tax;
	private float totalSalary;

	
	public int getId(){
		return id;
	}
	public void setId(int id){
		this.id=id;
	}
	public String getName(){
		return name;
	}
	public void setName(String name){
		this.name=name;
	}
	public float getBasicSalary(){
		return basicSalary;
	}
	public void setBasicSalary(float basicSalary){
		this.basicSalary = basicSalary;
	}
	public float getDa(){
		return da;
	}
	public void setDa(float da){
		this.da = da;
	}
	public float getHra(){
		return hra;
	}
	public void setHra(float hra){
		this.hra = hra;
	}
	public float getTax(){
		return tax;
	}
	public void setTax(float tax){
		this.tax = tax;
	}
	public float getTotalSalary(){
		return totalSalary;
	}
	public void setTotalSalary(float totalSalary){
		this.totalSalary = totalSalary;
	}
	

	@Override
	public String toString(){
		return "Employee [ ID =" + id + ", Name =" + name + ", Basic Salary =" + basicSalary + ", Da(%) = " + da + ", Hra(%) = "  + hra + ", Tax(%) = "  + tax + ", Total Salary  = "  + totalSalary + "  ]";
	}
}