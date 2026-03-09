package ss2_06;

public class Main {
    public static void main(String[] args) {
        UserProcessor userProcessor=UserUtils::convertToUpperCase;
        System.out.println(userProcessor.process(new User("nam","123456")));

    }
}
