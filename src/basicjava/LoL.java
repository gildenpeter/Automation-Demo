package basicjava;

public class LoL {
	
	String champ;
	String lane;
	double winRate;
	
	public void printDetails() {
		System.out.println("Champion Name : "+champ);
		System.out.println("Playable Lanes : "+lane);
		System.out.println("Win ratio : "+winRate);
		
	}
	

	public static void main(String[] args) {
		
		LoL champ1=new LoL();
		champ1.champ="Yasuo";
		champ1.lane="Mid , Top";
		champ1.winRate=55.5;
		champ1.printDetails();
		
		LoL champ2=new LoL();
		champ2.champ="Darius";
		champ2.lane="Top";
		champ2.winRate=70;
		champ2.printDetails();
		
	}

}
