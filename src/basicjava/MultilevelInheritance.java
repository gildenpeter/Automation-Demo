package basicjava;
class animal{
	public void animalMethod() {
		System.out.println("Animal Method");
	}
}
class dog extends animal{
	public void dogMethod() {
		System.out.println("Dog : bark");
	}
}
class pup extends dog {
	public void pupMethod() {
		System.out.println("Pup : Breed");
	}
}

public class MultilevelInheritance {

	public static void main(String[] args) {
		pup ob=new pup();
		ob.animalMethod();
		ob.pupMethod();
		
	}

}
