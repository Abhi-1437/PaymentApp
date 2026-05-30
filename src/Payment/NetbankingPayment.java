package Payment;

public class NetbankingPayment extends Pay{
	
	public void pay(double amount) {
		System.out.println("Card Payment Successfully");
		System.out.println("Amount Paid: "+amount);
	}

}
