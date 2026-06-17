package bankpackage;

/**
 * Represents a bank that manages accounts.
 */
public interface Bank {

    /**
     * Adds a bank account to the bank.
     *
     * @param account the account to add
     */
    void addAccount(BankAccount account);

    /**
     * Retrieves a bank account by its identifier.
     *
     * @param id the account identifier
     * @return the matching {@code BankAccount} or {@code null} if not found
     */
    BankAccount getId(int id);

}