package exception;

public class AccountFrozenException extends Exception {
	/**
	 * Constructs a new {@code AccountFrozenException} with the specified detail
	 * message.
	 *
	 * @param message the detail message
	 */
	private String message;

	public AccountFrozenException(String message) {
		super(message);
		this.message = message;
	}

	@Override
	public String getMessage() {
		return this.message;
	}

}
