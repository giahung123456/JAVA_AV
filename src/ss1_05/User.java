package ss1_05;

public class User {
    private int age;

    public User() {
    }

    public User(int age) {
        this.age = age;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) throws InvalidAgeException{
            if(age<0){
                throw new InvalidAgeException("Age cannot be less than 0");
            }else {
                this.age = age;
        }
    }



}
