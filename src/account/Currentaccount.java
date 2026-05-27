package account;

public class Currentaccount extends Account {

	public Currentaccount(int accountNumber, double balance) {
		super(accountNumber, balance);
	}
	
	@Override
	public void withdraw(double amount) {
		balance =balance-amount;
		System.out.println(amount+"Withdraw from Current Account");
	}

}