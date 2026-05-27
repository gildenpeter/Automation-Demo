package basicjava;

class Animal{
	public void animalMethod() {
		System.out.println("Animal method");
	}
}
class Lion extends Animal{
	public void  lionMethod() {
		System.out.println("Lion method");
	}
}
class Tiger extends Animal{
	public void tigerMethod() {
		System.out.println("Tiger method");
	}
}

public class HierarchicalInheritance {

	public static void main(String[] args) {
		Lion ob1=new Lion();
		ob1.lionMethod();
		ob1.animalMethod();
		
		Tiger ob2=new Tiger();
		ob2.tigerMethod();
		ob2.animalMethod();
	
	}

}
