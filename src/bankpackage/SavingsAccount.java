package bankpackage;

/**
 * Represents a savings account with an associated owner name.
 */
public class SavingsAccount extends BankAccount {

    /** The owner's name for this savings account. */
    private final String ownerName;

    /**
     * Constructs a new {@code SavingsAccount}.
     *
     * @param id the account identifier
     * @param ownerName the name of the account owner
     */
    public SavingsAccount(int id, String ownerName) {
        super(id);
        this.ownerName = ownerName;
    }

    /**
     * Returns the owner name for this account.
     *
     * @return the owner's name
     */
    public String getOwnerName() {
        return this.ownerName;
    }
}
