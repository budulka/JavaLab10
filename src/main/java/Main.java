
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println("Do you want to enter or use default value (Hello world)? [y/n]: ");
        Scanner scanner = new Scanner(System.in);
        String input;
        do {
           input =  scanner.nextLine();
        } while (!Objects.equals(input, "y") && !Objects.equals(input, "n"));
        String defaultValue = "Hello world";

        if (Objects.equals(input, "y")) {
            defaultValue = scanner.nextLine();
        }

        Field value = String.class.getDeclaredField("value");
        value.setAccessible(true);

        System.out.println("Do you want to enter the value to replace with or use default value (123)? [y/n]: ");
        String rep = "123";

        do {
            input =  scanner.nextLine();
        } while (!Objects.equals(input, "y") && !Objects.equals(input, "n"));

        if (Objects.equals(input, "y")) {
            rep = scanner.nextLine();
        }

        byte[] repl = rep.getBytes(StandardCharsets.ISO_8859_1);
        value.set(defaultValue, repl);
        System.out.println(defaultValue);
    }
}