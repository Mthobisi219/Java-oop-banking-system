
public abstract class Account {
	
	
	private String accountNumber;
	private String accountHolder;
	private double balance; //Encapsulation
	
	public Account(String accountNumber,String accountHolder,double balance) {
		
		this.accountNumber = accountNumber;
		this.accountHolder = accountHolder;
		this.balance = balance;
				
	}
	
	public void deposit(double amount) {
		
		balance += amount;
		System.out.println("Deposited R" + amount);
		System.out.println("Current Balance: R" + balance);
		
		
	} 
	
	public void withdraw(double amount) {
		
		if(amount <= balance) {
			balance -= amount;
			System.out.println("Withdrawn: R" + amount);
			System.out.println("Remaining Balance R" + balance);
			
		} else {
			System.out.println("Insufficient funds");
		}
		
	}
	
	
	
	public void transfer(Account destination, double amount) {

	    if (amount > 0 && amount <= balance) {

	        balance -= amount;
	        destination.deposit(amount);

	        System.out.println("Transferred R" + amount);

	    } else {

	        System.out.println("Transfer failed. Insufficient funds.");

	    }
	}
	
	
	
	
	public double getBalance() {
		return balance;
	}
	
	
	public String getAccountNumber() {
	    return accountNumber;
	}

	public String getAccountHolder() {
	    return accountHolder;
	}
	
	
	public abstract double calculateInterest();
	
	
	

}
