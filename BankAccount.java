
public class BankAccount {
	private int accountNumber;
	private String accountHolderName;
	private int pin;
	private double balance;
	public BankAccount(int accountNumber, String accountHolderName, int pin, double balance) {
		this.accountNumber = accountNumber;
		this.accountHolderName = accountHolderName;
		this.pin = pin;
		this.balance = balance;
	}
	public boolean login(int enteredAccountNumber, int enteredPin) {
		return accountNumber == enteredAccountNumber && enteredPin == pin;
	}
	public void checkBalance() {
		System.out.println("Current balance: " + balance);
	}
	int getAccountNumber() {
		return accountNumber;
	}
	public void deposit(double amount) {
		if (amount > 0) {
			balance += amount;
			System.out.println("Amount deposited successfully");
			System.out.println("Updated balance: " + balance);
		}
		else {
			System.out.println("Invalid deposit");
		}
	}
	public boolean withdraw(double amount) {
		if (amount <= 0) {
			System.out.println("Invalid withdrawal amount");
			return false;
			
		}
		else if (amount > balance)  {
			System.out.println("Insufficient balance");
			return false;
		}
		balance -= amount;
		System.out.println("Amount withdrawn successfully");
		System.out.println("Updated balance: " + balance);
		return true;
	}

	public void displayAccountDetails() {
		System.out.println("Account Number: " + accountNumber);
		System.out.println("Account Holder Name: " + accountHolderName);
	}
	public void receiveAmount(double amount) {
		balance += amount;
	}
	public void transferAmount(BankAccount receiver, double amount) {
		if (amount <= 0) {
			System.out.println("Invalid Transfer Amount");
			return;
		} if (amount > balance) {
			System.out.println("Insufficient Balance.");
			return;
		}
		balance -= amount;
		receiver.receiveAmount(amount);
		System.out.println("Transfer Successful");
		System.out.println("Amount Transferred: " + amount);
		System.out.println("Updated Balance: " + balance);
	}
}