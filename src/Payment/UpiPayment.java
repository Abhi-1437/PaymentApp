package Payment;

public class UpiPayment extends Pay{
	public void pay(double amount) {
		System.out.println("Upi Payment Successfully");
		System.out.println("amount paid: " +amount);
	}

}
