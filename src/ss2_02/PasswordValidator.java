package ss2_02;
@FunctionalInterface
public interface PasswordValidator {
    boolean validate(String password);
}
