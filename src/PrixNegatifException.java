
public class PrixNegatifException extends Exception{
	private static final long serialVersionUID = 1L;

	public PrixNegatifException(String message) {
        super(message);
    }
    
    public PrixNegatifException(String message, Throwable cause) {
        super(message, cause);
    }
}
