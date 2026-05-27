package basicjava;

public class bankAcct {
	int AcctNo;
	String Name;
	double Bal;
	
	public bankAcct(int AcctNo, String Name,double Bal) {
		this.AcctNo=AcctNo;
		this.Name=Name;
		this.Bal=Bal;
		
	}
	
	public void printDtls() {
		System.out.println("Account Number = " +AcctNo);
		System.out.println("Name = " +Name);
		System.out.println("Balance = " +Bal);

	}

	public static void main(String[] args) {
		
		bankAcct Acct1=new bankAcct(101, "brian", 500000);
		 Acct1.printDtls();
	}

}
