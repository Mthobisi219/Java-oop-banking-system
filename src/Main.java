import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        SavingsAccount savings =
                new SavingsAccount("001", "John", 10000);

        CurrentAccount current =
                new CurrentAccount("002", "Doe", 5000);

        ArrayList<String> transactions = new ArrayList<>();

        int choice;

        do {

            System.out.println("\n===== BANKING SYSTEM =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Transfer");
            System.out.println("4. View Balance");
            System.out.println("5. Calculate Interest");
            System.out.println("6. Apply for Loan");
            System.out.println("7. Transaction History");
            System.out.println("8. Exit");
            System.out.print("Choose option: ");

            choice = input.nextInt();

            switch (choice) {

                case 1:

                    System.out.println("1. Savings");
                    System.out.println("2. Current");

                    int acc = input.nextInt();

                    System.out.print("Amount: ");
                    double deposit = input.nextDouble();

                    if(acc == 1){
                        savings.deposit(deposit);
                        transactions.add("Deposited R" + deposit + " to Savings");
                    }
                    else{
                        current.deposit(deposit);
                        transactions.add("Deposited R" + deposit + " to Current");
                    }

                    break;

                case 2:

                    System.out.println("1. Savings");
                    System.out.println("2. Current");

                    acc = input.nextInt();

                    System.out.print("Amount: ");
                    double withdraw = input.nextDouble();

                    if(acc == 1){
                        savings.withdraw(withdraw);
                        transactions.add("Withdraw R" + withdraw + " from Savings");
                    }
                    else{
                        current.withdraw(withdraw);
                        transactions.add("Withdraw R" + withdraw + " from Current");
                    }

                    break;

                case 3:

                    System.out.println("1. Savings -> Current");
                    System.out.println("2. Current -> Savings");

                    int transferChoice = input.nextInt();

                    System.out.print("Amount: ");
                    double transfer = input.nextDouble();

                    if(transferChoice == 1){
                        savings.transfer(current, transfer);
                        transactions.add("Transfer R" + transfer +
                                " Savings -> Current");
                    }
                    else{
                        current.transfer(savings, transfer);
                        transactions.add("Transfer R" + transfer +
                                " Current -> Savings");
                    }

                    break;

                case 4:

                    System.out.println("\nBalances");
                    System.out.println("Savings: R" + savings.getBalance());
                    System.out.println("Current: R" + current.getBalance());

                    break;

                case 5:

                    System.out.println("Savings Interest: R"
                            + savings.calculateInterest());

                    System.out.println("Current Interest: R"
                            + current.calculateInterest());

                    break;

                case 6:

                    System.out.print("Loan Amount: ");
                    double loanAmount = input.nextDouble();

                    Loan loan = new Loan(loanAmount);

                    System.out.println("Interest: R"
                            + loan.calculateLoanInterest());

                    System.out.println("Total Payment: R"
                            + loan.totalPayment());

                    transactions.add("Loan taken R" + loanAmount);

                    break;

                case 7:

                    System.out.println("\nTRANSACTION HISTORY");

                    for(String t : transactions){
                        System.out.println(t);
                    }

                    break;

                case 8:

                    System.out.println("Thank you for using the system.");

                    break;

                default:
                    System.out.println("Invalid option");
            }

        } while(choice != 8);

        input.close();
    }
}