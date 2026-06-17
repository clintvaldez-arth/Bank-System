package bankpackage;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Represents a single account transaction with type, amount and timestamp.
 */
public final class Transaction {

    /** Transaction type, e.g. \"Deposit\" or \"Withdraw\". */
    private final String type;

    /** Transaction amount. */
    private final double amount;

    /** Time when the transaction was created. */
    private final LocalDateTime time_stamp;

    /**
     * Constructs a new {@code Transaction}.
     *
     * @param type the transaction type; must not be {@code null}
     * @param amount the transaction amount
     */
    public Transaction(String type, double amount) {
        if (type == null) {
            throw new IllegalArgumentException("Type cannot be null.");
        }
        this.type = type;
        this.amount = amount;
        this.time_stamp = LocalDateTime.now();
    }

    /**
     * Returns the transaction type.
     *
     * @return the type
     */
    public String getType() {
        return this.type;
    }

    /**
     * Returns the transaction amount.
     *
     * @return the amount
     */
    public double getAmount() {
        return this.amount;
    }

    /**
     * Returns the timestamp when the transaction was created.
     *
     * @return the timestamp
     */
    public LocalDateTime getTimestamp() {
        return this.time_stamp;
    }

    @Override
    public String toString() {
        return String.format("%s - [amount: %.2f] at %s",
                this.type,
                this.amount,
                this.time_stamp.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
    }
}
