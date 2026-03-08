package ss1_02;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            int a = input.nextInt();
            int c=12/a;
            System.out.println(c);
        }catch(ArithmeticException e){

            e.printStackTrace();
        }finally{
            System.out.println("xong");
            input.close();
        }
    }
}
