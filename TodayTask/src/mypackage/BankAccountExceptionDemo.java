package mypackage;

public class BankAccountExceptionDemo {

	public static void main(String[] args) {
		BankAccount account = new BankAccount("Hasan Dachepalli", 10000);
		account.deposit(100);
		try {
		account.withdraw(100);
		account.withdraw(1000);
		account.withdraw(1000); // only first 
		account.withdraw(1000);
		account.withdraw(1000);
		}catch(InSufficientBalanceException e){
			System.out.println("Exception caught: " + e.getMessage());			
		}

		System.out.println("Final Balance: " + account.getBalance());
	}

}
