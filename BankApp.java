import java.util.*;
public class BankApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		BankAccount[] accounts = new BankAccount[4];
		accounts[0] = new BankAccount(1001, "Rahul", 1234, 5000.0);
		accounts[1] = new BankAccount(1002, "Priya", 2345, 8000.0);
		accounts[2] = new BankAccount(1003, "Amit", 3456, 3000.0);
		accounts[3] = new BankAccount(1004, "Sneha", 4567, 10000.0);
		System.out.print("Enter Account Number: ");
		int accountNo = sc.nextInt();
		System.out.print("Enter PIN: ");
		int pin = sc.nextInt();
		BankAccount loggedInAccount = null;
		for (int i = 0; i < accounts.length; i++) {
			if(accounts[i].login(accountNo, pin)) {
				loggedInAccount = accounts[i];
				break;
			}
		}
		if (loggedInAccount == null) {
			System.out.println("Invalid Account Number or PIN");
			return;
		} else {
			System.out.println("Login Successful");
		}
		int choice;
		do {
			System.out.println("\n1.Check Balance");
		    System.out.println("2.Deposit");
		    System.out.println("3.Withdraw");
		    System.out.println("4.Display Details");
		    System.out.println("5.Transfer Amount");
		    System.out.println("6.Exit");

		    choice=sc.nextInt();

		    switch(choice)
		    {
		    case 1: loggedInAccount.checkBalance();
		    		break;
		    case 2: System.out.println("Enter amount:");
		    		double depAmount = sc.nextDouble();
		    		loggedInAccount.deposit(depAmount);
		    		break;
		    case 3: System.out.println("Enter amount");
		    		double withdrawAmt = sc.nextDouble();
		    		loggedInAccount.withdraw(withdrawAmt);
		    		break;
		    case 4: loggedInAccount.displayAccountDetails();
		    		break;
		    case 5: System.out.println("Enter receiver account number:");
		    		int receiverNo = sc.nextInt();
		    		BankAccount receiverAccount = null;
		    		for (int i = 0; i < accounts.length; i++) {
		    			if(accounts[i].getAccountNumber() == receiverNo) {
		    				receiverAccount = accounts[i];
		    				break;
		    			}
		    		} 
		    		if (receiverAccount == null) {
		    			System.out.println("Receiver Account Not Found");
		    		} 
		    		else if (receiverAccount == loggedInAccount) {
		    			System.out.println("Cannot transfer amount to the same account");
		    		}
		    		else {
		    			System.out.println("Enter transfer amount");
		    			double amount = sc.nextDouble();
		    			loggedInAccount.transferAmount(receiverAccount,  amount);
		    		}
		    		break;
		    case 6: System.out.println("Thank you for using the Bank Application");
		    		break;
		    default:System.out.println("Invalid choice");
		    }
		} while(choice != 6);
	}

}
