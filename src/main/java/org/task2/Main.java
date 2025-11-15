package org.task2;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URL;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;

public class Main {
    private static ResourceBundle messages;

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        setupLanguage(scanner);

        System.out.print(messages.getString("menu.enter.file.path"));
        String filePath = scanner.nextLine();

        LongestLineFounder lf = new LongestLineFounder(filePath);
        String line = lf.readFile();
        System.out.println(messages.getString("menu.longest.line") + line);

        System.out.print(messages.getString("menu.enter.cipher.path"));
        String cipherPath = scanner.nextLine();

        try (FileOutputStream fos = new FileOutputStream(cipherPath)) {
            ShiftCypher sc = new ShiftCypher(2, fos);
            scanner.nextLine();

            System.out.print(messages.getString("menu.enter.text"));
            String textToCipher = scanner.nextLine();
            sc.cypherString(textToCipher);
        }

        try (FileInputStream fis = new FileInputStream(cipherPath)) {
            ShiftDecypher sd = new ShiftDecypher(2, fis);
            String result = sd.decode();
            System.out.println(messages.getString("menu.deciphered") + result);
        }

        System.out.println(messages.getString("menu.top.tags"));
        TagCounter.sortTags(new URL("https://en.wikipedia.org/wiki/Main_Page"));

        scanner.close();
    }

    private static void setupLanguage(Scanner scanner) {
        System.out.println("Choose language / Оберіть мову:");
        System.out.println("1 - English");
        System.out.println("2 - Українська");
        System.out.print("> ");

        String choice = scanner.nextLine();
        Locale locale;

        switch (choice) {
            case "1":
                locale = new Locale("en", "US");
                break;
            case "2":
                locale = new Locale("uk", "UA");
                break;
            default:
                System.out.println("Invalid choice. Using English / Невірний вибір. Використовується англійська.");
                locale = new Locale("en", "US");
        }

        messages = ResourceBundle.getBundle("messages", locale);
    }
}