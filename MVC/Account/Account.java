//Model
public class Account{
	private int accNo;
	private String holderName;
	
	public static final float minBalance = 5000;
	public static final float  limit = 200000;
	
	private float balance;
	private String mob;
	private String address;

	public int getAccNo(){
		return accNo;
	}
	public void setAccNo(int accNo){
		this.accNo = accNo;
	}
	public String getHolderName(){
		return holderName;
	}
	public void setHolderName(String holderName){
		this.holderName = holderName;
	}
	public float getBalance(){
		return balance;
	}
	public void setBalance(float balance){
		this.balance = balance;
	}
	public String getMob(){
		return mob;
	}
	public void setMob(String mob){
		this.mob = mob;
	}
	public String getAddress(){
		return address;
	}
	public void setAddress(String address){
		this.address = address;
	}

	@Override
	public String toString(){
		return "Account [Account Number = "+ accNo +",Holder Name = "+ holderName +",Balance = "+ balance +",Mobile= "+ mob +",Address = "+ address +"]";
	}




}