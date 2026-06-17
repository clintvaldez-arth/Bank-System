package bankpackage;

import java.util.ArrayList;
import java.util.List;

import exception.AccountFrozenException;
import exception.InvalidAmountException;
import exception.InsufficientFundException;

/**
 * Represents a simple bank account that supports deposits, withdrawals,
 * freezing/unfreezing and maintains a transaction history.
 */
public class BankAccount {

    /** Current account balance. */
    private double balance;

    /** Whether the account is frozen. */
    private boolean isFrozen;

    /** History of transactions for this account. */
    private final List<Transaction> transactionHistory;

    /** Account identifier. */
    private final int id;

    /**
     * Constructs a new {@code BankAccount} with the specified identifier.
     *
     * @param id the account identifier
     */
    public BankAccount(int id) {
        this.id = id;
        this.balance = 0.0;
        this.isFrozen = false;
        this.transactionHistory = new ArrayList<>();
    }

    /**
     * Deposits the specified amount into the account.
     *
     * @param amount the amount to deposit; must be positive
     */
    public void deposit(double amount) throws AccountFrozenException, InvalidAmountException {
        if (this.isFrozen) {
            throw new IllegalStateException("Sorry, your account is frozen, Cant deposit.");
        }
        
		if (amount <= 0) {
			throw new InvalidAmountException("Invalid input. Amount must be positive.");
		}

        if (amount > 0) {
            this.balance += amount;
            System.out.println(String.format("Successfully deposited - [amount: %.2f]", amount));
            
            Transaction newDeposit = new Transaction("Deposit", amount);
            this.transactionHistory.add(newDeposit);
        } else {
            System.out.println("Invalid transaction, please try again.");
        }
    }

    /**
     * Withdraws the specified amount from the account.
     *
     * @param amount the amount to withdraw; must be positive and less than or equal to the balance
     */
    public void withdraw(double amount) throws AccountFrozenException, InvalidAmountException, InsufficientFundException {
        if (this.isFrozen) {
            throw new AccountFrozenException("Sorry, your account is frozen, Cant withdraw.");
        }

        if (amount <= 0) {
            throw new InvalidAmountException("Invalid input. Amount must be positive.");
        }

        if (amount > this.balance) {
            System.out.println(String.format("Withdrawing amount: %.2f ...", amount));
            throw new InsufficientFundException("Sorry,Insufficient fund for this transaction. Please check your balance and try again.");
        }

        this.balance -= amount;
        System.out.println(String.format("Withdrawing amount: %.2f ...", amount));
        System.out.println(String.format("Successfully withdrew! - [amount: %.2f]", amount));
        
        Transaction newWithdraw = new Transaction("Withdraw", amount);
        this.transactionHistory.add(newWithdraw);
    }

    /**
     * Returns the current account balance.
     *
     * @return the current balance
     */
    public double getBalance() {
        return this.balance;
    }

    /**
     * Freezes the account.
     */
    public void freezeAccount() {
        this.isFrozen = true;
        System.out.println("Account status updated: FROZEN");
    }

    /**
     * Unfreezes the account.
     */
    public void unfreezeAccount() {
        this.isFrozen = false;
        System.out.println("Account status updated: UNFROZEN");
    }

    /**
     * Returns whether the account is frozen.
     *
     * @return {@code true} if the account is frozen; {@code false} otherwise
     */
    public boolean isFrozen() {
        return this.isFrozen;
    }

    /**
     * Returns the account identifier.
     *
     * @return the account id
     */
    public int getId() {
        return this.id;
    }
    
}
