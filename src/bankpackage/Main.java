package bankpackage;

import exception.AccountFrozenException;
import exception.InsufficientFundException;
import exception.InvalidAmountException;

/**
 * Simple application entry point to demonstrate account operations.
 */
public final class Main {

    private Main() {
        // Prevent instantiation
    }

    /**
     * Demonstrates basic operations on BankAccount and SavingsAccount.
     *
     * @param args command-line arguments (unused)
     * @throws InvalidAmountException 
     * @throws AccountFrozenException 
     * @throws InsufficientFundException 
     */
    public static void main(String[] args) throws AccountFrozenException, InvalidAmountException, InsufficientFundException {
        BankAccount account = new BankAccount(1);
        SavingsAccount savings = new SavingsAccount(1, "Eren");
        
        System.out.println("===================Processing===========================");
        account.deposit(150.00);
        account.withdraw(40.25);
        System.out.println("======================Done==============================\n");
        
        System.out.println("===================Processing===========================");
        savings.deposit(300.00);
//      savings.freezeAccount();
        System.out.println("======================Done==============================\n");
        
        System.out.println("========================================================");
        savings.withdraw(50.00);
        System.out.println("========================================================");

        System.out.println(String.format("Account id:%d balance:%.2f", account.getId(), account.getBalance()));
        System.out.println(String.format("Savings id:%d owner:%s balance:%.2f", savings.getId(), savings.getOwnerName(), savings.getBalance()));
        
        
		}
    }
