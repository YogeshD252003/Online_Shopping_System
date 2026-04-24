package Online_Shopping_System;

public class Customer {

	String name;
	double total_amount;
	
	
	
	public Customer(String name, double  total_amount) {
		super();
		this.name = name;
		this.total_amount = total_amount;
	}



	void Cal_discount() {
		System.out.println("Discount ");
		
	}
}

 class Regular extends Customer
{
	

	public Regular(String name, double total_amount) {
		super(name, total_amount);
		
	}

	@Override
	void Cal_discount() {
		
		double dis=0.05*total_amount;
		double result=total_amount-dis;
		
		System.out.println("Regular customer after discount of 5% is :"+result);
		
	}
	
}

 class primier extends Customer
{

	
	public primier(String name, double total_amount) {
		super(name, total_amount);
		
	}

	@Override
	void Cal_discount() {
	
		double dis=0.15 * total_amount;
		double result=total_amount-dis;
		System.out.println("Primiun customer after discount of 10% is :"+result);
	}
	
}

 class discount{
	void discounting(Customer ref) {
		ref.Cal_discount();
	}
}
