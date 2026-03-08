package ss1_05;



public class Main {
    public static void main(String[] args) {
        User user=new User();
        try {
            user.setAge(-1);
        }catch (Exception e){
            System.err.println(e.getMessage());
        }
    }
}
