package ss1_05;

public class InvalidAgeException extends Exception {
    private String msg;
    public InvalidAgeException(String msg) {
        this.msg = msg;
        super(msg);
    }
}
