
public class Loan {
	
	private double amount;
	private double interestRate;
	
	public Loan(double amount) {
		this.amount = amount;
		this.interestRate = 0.10;
	}
	
	
	public double calculateLoanInterest() {
		
		return amount * interestRate;
		
	} 
	
	
	public double totalPayment() {
		
		return amount + calculateLoanInterest();
	}
	

}
