package basicjava;

interface Bike{
	public void acceleration();
	public void Speed();
}

interface Vechicle{
	public void mileage();
}

class kudukudu1000 implements Bike,Vechicle{

	@Override
	public void mileage() {
		System.out.println("Bike mileage= 25");
	}

	@Override
	public void acceleration() {
		 System.out.println("Bike acceleration=km/hr");
		
	}

	@Override
	public void Speed() {
		
		
	}
	
}
	


public class InterfacePg1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
