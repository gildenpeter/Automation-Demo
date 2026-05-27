package basicjava;

public class AccessModifier {
	private String Lang;
	int num;
	protected String name;
	
	public void printDtls(){
		System.out.println("Language= "+Lang);
	}

	public static void main(String[] args) {
		AccessModifier ob=new AccessModifier();
		ob.Lang="Mal";
		ob.num=123;
		ob.name="brian";
		ob.printDtls();
	}

}
