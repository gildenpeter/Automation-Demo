package basicjava;

class BasicAnimal{
	public void basicAnimalMethod() {
		System.out.println("Eat");
		System.out.println("Sleep");
	}
}
class Monkey extends BasicAnimal{
	public void jumpMethod() {
		System.out.println("Jump");
	}
}
class Human extends Monkey{
	public void speakMethod() {
		System.out.println("Speak");
	}
	public void thinkMethod() {	
		System.out.println("Think");
	}
		
	}


public class inherFT {

	public static void main(String[] args) {
		Human ob1=new Human();
		ob1.speakMethod();
		ob1.thinkMethod();
		ob1.jumpMethod();
	}

}
