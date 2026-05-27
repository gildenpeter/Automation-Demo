package basicjava;

public class WweWinRoster {
	
	String Name;
	int Wins;
	
	public WweWinRoster(String Name, int Wins) {
		this.Name=Name;
		this.Wins=Wins;
	}
	
	public void prindtls() {
		System.out.println("Super Stars Name : "+Name);
		System.out.println("No of Wins : "+Wins);
		
	}

	public static void main(String[] args) {
	
		WweWinRoster champ1=new WweWinRoster("Under tiger", 1000);
		champ1.prindtls();
		WweWinRoster champ2=new WweWinRoster("Goldburg", 962);
		champ2.prindtls();
	}
	

}
