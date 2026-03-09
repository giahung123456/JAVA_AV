package ss2_03;
@FunctionalInterface
public interface Authenticatable {
    String getPassword();
    default boolean isAuthenticated(){
        return getPassword() != null&& !getPassword().isEmpty();
    }
    static void encrypt(String rawPassword){
        rawPassword = rawPassword.trim();

    }

}
