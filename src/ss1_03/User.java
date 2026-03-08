package ss1_03;

public class User {
    private int age;

    public User() {
    }

    public  User(int age) {
        this.age = age;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
            if(age<0){
                throw new IllegalArgumentException("Age cannot be less than 0");
            }else {
                this.age = age;
        }
    }



}
