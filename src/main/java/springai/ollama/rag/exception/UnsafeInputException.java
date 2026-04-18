package springai.ollama.rag.exception;

public class UnsafeInputException extends RuntimeException {
    public UnsafeInputException(String message) {
        super(message);
    }
}
