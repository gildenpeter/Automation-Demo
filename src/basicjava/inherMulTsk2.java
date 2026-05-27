package basicjava;
class TvRemote{
	public void onnMethod() {
		System.out.println("ONN");
	}
	public void offMethod() {
		System.out.println("OFF");
	}
}
class SmartTvRmote extends TvRemote{
	public void touchMethod() {
		System.out.println("Touch");
	}
	public void onlineMethod() {
		System.out.println("online platfor Access keys");
	}
}
class Tv extends SmartTvRmote{
	public void wifiMethod() {
		System.out.println("Screencast");
	}
}

public class inherMulTsk2 {

	public static void main(String[] args) {
		Tv ob=new Tv();
		ob.wifiMethod();
		ob.onnMethod();
		ob.offMethod();
		ob.touchMethod();
		ob.onlineMethod();
		

	}

}
