import com.sun.net.httpserver.Authenticator;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Account {
	private String accountNumber;
	private String accountHolderName;
	private double balance;

	public Account(String accountNumber, String accountHolderName, double balance) {
		this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
	}

	public String getAccountNumber() {
		// Your code here
		return accountNumber;
	}

	public String getAccountHolderName() {
		// Your code here
		return accountHolderName;
	}

	public double getBalance() {
		// Your code here
		return balance;
	}

	public void deposit(double amount) {
		balance += amount;
        System.out.println("Current Balance: "+balance);
	}

	public void withdraw(double amount) {
		balance -= amount;
        System.out.println("Balance after withdraw: " + balance);
	}
}

public class Bank {
	private List<Account> accounts;

	public Bank() {
		this.accounts = new LinkedList<>();
	}

	public void addAccount(Account account) {
		accounts.add(account);
	}

	public Account findAccount(String accountNumber) {
		for(Account acc : accounts){
            if(acc.getAccountNumber().equals(accountNumber)){
                return acc;
            }
        }
        return null;
	}

	public void transferFunds(String fromAccountNum, String toAccountNum, double amount) {
		// Your code here
        Account fromAccount = null;
        Account toAccount= null;

        for(Account acc : accounts){
            if(acc.getAccountNumber().equals(fromAccountNum)){
                fromAccount = acc;
            }
            if(acc.getAccountNumber().equals(toAccountNum)){
                toAccount = acc;
            }
        }
        if(fromAccount == null){
            System.out.println("Error: Source Account not found");
            return;
        }
        if(toAccount == null){
            System.out.println("Error: Destination Account not found");
            return;
        }
        if(fromAccount.getBalance()<amount){
            System.out.println("Insufficient Funds...!");
            return;
        }
        fromAccount.withdraw(amount);
        toAccount.deposit(amount);
	}
}