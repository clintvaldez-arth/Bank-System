package exception;

public class InsufficientFundException extends Exception {
	/**
	 * Constructs a new {@code InsufficientFundException} with the specified detail
	 * message.
	 *
	 * @param message the detail message
	 */
	private String message;
	
	public InsufficientFundException(String message) {
		super(message);
		this.message = message;
	}
	
	@Override
	public String getMessage() {
		return this.message;
	}
}
