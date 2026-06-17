package exception;

public class InvalidAmountException extends Exception {
	/**
	 * Constructs a new {@code InvalidAmountException} with the specified detail
	 * message.
	 *
	 * @param message the detail message
	 */
	private String message;

	public InvalidAmountException(String message) {
		super(message);
		this.message = message;
	}

	@Override
	public String getMessage() {
		return this.message;
	}	

}
