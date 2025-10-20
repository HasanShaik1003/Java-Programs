package mypackage;

public class BankAccount {
	private double balance;
	String accountHolder;
	private static final double MINIMUM_BALANCE = 7000.0;

	public BankAccount(String name, double initialBalance) {
		this.accountHolder = name;
		this.balance = initialBalance;
	}

	public void deposit(double amount) {
		balance += amount;
		System.out.println("Deposited: " + amount + ", New balance: " + balance + " Account Holder: " + accountHolder);
	}

	public void withdraw(double amount) throws InSufficientBalanceException {
		if (balance - amount < MINIMUM_BALANCE) {
			throw new InSufficientBalanceException(
					"Cannot withdraw " + amount + ", Minimum balance of " + MINIMUM_BALANCE + " must be maintained.");
		}
		balance -= amount;
		System.out.println("Withdrawn: " + amount + ", New Balance :" + balance + " Account Holder: " + accountHolder);
	}

	public String getBalance() {
		return "Account Holder: " + " " + accountHolder + " " + balance;
	}

}
