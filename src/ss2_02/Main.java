package ss2_02;

public class Main {
    public static void main(String[] args) {
        PasswordValidator passwordValidator =a ->a.length()>5;
        System.out.println(passwordValidator.validate("1234"));
    }
}
