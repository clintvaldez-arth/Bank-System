package bankpackage;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Manages bank accounts for the application.
 */
public class BankAccountManager implements Bank {

    /** Mapping from account id to account instance. */
    private final Map<Integer, BankAccount> accounts;

    /**
     * Constructs a new {@code BankAccountManager}.
     */
    public BankAccountManager() {
        this.accounts = new HashMap<>();
    }

    /**
     * Adds a bank account to the manager.
     *
     * @param account the account to add; must not be {@code null} and id must be non-zero
     * @throws IllegalArgumentException if the account is {@code null}, id is zero, or id already exists
     */
    @Override
    public void addAccount(BankAccount account) {
        Objects.requireNonNull(account, "Account cannot be null.");
        if (account.getId() == 0) {
            throw new IllegalArgumentException("Account ID cannot be zero.");
        }
        if (this.accounts.containsKey(account.getId())) {
            throw new IllegalArgumentException(String.format("Account with ID %d already exists.", account.getId()));
        }
        this.accounts.put(account.getId(), account);
    }

    /**
     * Retrieves a bank account by its identifier.
     *
     * @param id the account identifier
     * @return the matching {@code BankAccount} or {@code null} if not found
     */
    @Override
    public BankAccount getId(int id) {
        return this.accounts.get(id);
    }

    /**
     * Prints a summary of all managed accounts to standard output.
     */
    public void listAccounts() {
        if (this.accounts.isEmpty()) {
            System.out.println("No accounts available.");
            return;
        }
        for (BankAccount account : this.accounts.values()) {
            System.out.println(String.format("Account id=%d balance=%.2f frozen=%b",
                    account.getId(), account.getBalance(), account.isFrozen()));
        }
    }
    
	public List<Transaction> filterTransactionsAtOrAbove(double amount, List<Transaction> transactions) {
		return transactions.stream()
				.filter(transaction -> transaction.getAmount() >= amount)
				.collect(Collectors.toList());
	}
	
	public List<Transaction> sortTransactionsByAmount(List<Transaction> transactions) {
		return transactions.stream()
				.sorted((t1, t2) -> Double.compare(t1.getAmount(), t2.getAmount()))
				.collect(Collectors.toList());
	}
    
}
