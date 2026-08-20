import java.util.Scanner;

public class Main {
    public static void main( String[] args ){
        System.out.println("hello word");

        String message = "uma mensagem qualquer";
        Integer age = 10;
        Float LittleNumer = 10.0f;
        Double BigNumber = 10.0d;

        System.out.println("age: " + age.toString());

        Scanner scanner = new Scanner(System.in);
        System.out.print("insira uma mensagem:");
        message = scanner.next();
        System.out.println("message: " + message);
    }
}