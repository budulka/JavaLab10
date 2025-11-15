package org.task2;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.logging.Logger;

public class ShiftDecypher extends FilterInputStream {
    private static final Logger logger = LoggerSetup.getLogger(ShiftDecypher.class);
    private int shift;

    public ShiftDecypher(int shift, InputStream in) {
        super(in);
        this.shift = shift;
        logger.info("Створено ShiftDecypher зі зсувом: " + shift);
    }

    @Override
    public int read() throws IOException {
        int b = super.read();
        if (b == -1) {
            logger.finest("Досягнуто кінця потоку");
            return -1;
        }
        int decrypted = (b - shift) % 255;
        logger.finest("Дешифрування байту: " + b + " -> " + decrypted + " (зсув: " + shift + ")");
        return decrypted;
    }

    public String decode() {
        logger.info("Початок дешифрування");
        StringBuilder sb = new StringBuilder();
        int bytesRead = 0;

        try {
            int b;
            while ((b = this.read()) != -1) {
                sb.append((char) b);
                bytesRead++;
            }
            logger.info("Успішно дешифровано " + bytesRead + " байтів");
            logger.fine("Дешифрований текст: " + (sb.length() > 100 ?
                    sb.substring(0, 100) + "..." : sb.toString()));

        } catch (IOException e) {
            logger.severe("Помилка при дешифруванні: " + e.getMessage());
            System.out.println("Error: " + e.getMessage());
        }

        return sb.toString();
    }

    public void setShift(int shift) {
        logger.info("Зміна зсуву з " + this.shift + " на " + shift);
        this.shift = shift;
    }
}