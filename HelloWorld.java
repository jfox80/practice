import java.util.*;
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        Scanner s =new Scanner(System.in);
        System.out.println("Enter your name:");
        String name = s.nextLine();
        System.out.println("Hello "+ name);
    }
}
