/**
 * Thrown when a withdrawal or transfer exceeds the funds available in an account.
 */
public class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}
