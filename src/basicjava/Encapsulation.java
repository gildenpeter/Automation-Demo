package basicjava;

 class Encapsulation {
	 
	 private int stAge;
	 private String stName;
	 public int getStAge() {
		 return stAge;
	 }
	 
	public String getStName() {
		return stName;
	}

	 public void setStName(String stName) {
		 this.stName = stName;
	 }

	 public void setStAge(int stAge) {
		 this.stAge = stAge;
	 }

	public static void main(String[] args) {
		Encapsulation ob=new Encapsulation();
		ob.setStAge(23);
		ob.getStAge();
		ob.setStName("brin");
		ob.getStName();
		System.out.println(ob.getStAge());
		System.out.println(ob.getStName());
	}

}
