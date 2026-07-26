


 //inheritance
public class CurrentAccount extends Account {

	public CurrentAccount(String accountNumber,String holder,double balance) {
		
		super(accountNumber,holder,balance);
		
	} 
	
	
	
	//Polymorphism
	@Override
	public double calculateInterest() {
		
		
		return getBalance()* 0.02;
	}

}
