

//Inheritance
public class SavingsAccount extends Account {

	public SavingsAccount(String accountNumber,String holder,double balance) {
	    
		super(accountNumber,holder,balance);
		
	}
	
	@Override
	public double calculateInterest() {
		
		return getBalance() * 0.05;
	}

}

