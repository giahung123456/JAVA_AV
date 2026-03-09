package ss2_04;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class Main {
    public static void main(String[] args) {
        List<User> users = new ArrayList<>();
        users.add(new User(1,"an",21));
        users.add(new User(2,"bob",22));
        users.add(new User(3,"alice",23));
        users.add(new User(4,"jack",24));
//        Function<User,String> function = u -> u.getUsername();
        Function<User,String> function = User::getUsername;
        System.out.println(function.apply(users.get(0)));


//        Consumer<User> consumer = (user)->{
//            System.out.println(user);
//        };
        Consumer<User> consumer = System.out::println;
        consumer.accept(users.get(1));

//        Supplier<User> supplier=()->new User();
        Supplier<User> supplier = User::new;
        System.out.println(supplier.get());


    }
}
