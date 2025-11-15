package org.task2;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;
import java.util.logging.*;

public class LongestLineFounder {
    private static final Logger logger = LoggerSetup.getLogger(LongestLineFounder.class);
    private String path;



    public LongestLineFounder(String path) {
        this.path = path;
        logger.info("Створено новий екземпляр LongestLineFounder для шляху: " + path);
    }

    public String readFile() throws IOException {
        logger.info("Початок читання файлу: " + path);

        int maxWordAmount = 0;
        String longestLine = null;
        int totalLines = 0;

        try (Scanner scanner = new Scanner(new File(path))) {
            logger.fine("Файл успішно відкрито для читання");

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                totalLines++;

                int words = line.split(" ").length;
                logger.finest("Рядок " + totalLines + ": кількість слів = " + words);

                if (words > maxWordAmount) {
                    maxWordAmount = words;
                    longestLine = line;
                    logger.fine("Знайдено новий найдовший рядок з " + words + " словами");
                }
            }

            logger.info("Файл успішно прочитано. Всього рядків: " + totalLines);
            logger.info("Найдовший рядок містить " + maxWordAmount + " слів");

            if (longestLine != null) {
                logger.fine("Найдовший рядок: " + (longestLine.length() > 100 ?
                        longestLine.substring(0, 100) + "..." : longestLine));
            } else {
                logger.warning("Не знайдено жодного рядка у файлі");
            }

        } catch (FileNotFoundException e) {
            logger.severe("Файл не знайдено: " + path);
            System.out.println("File not found");
            throw e;
        } catch (Exception e) {
            logger.severe("Помилка при читанні файлу: " + e.getMessage());
            throw e;
        }

        return longestLine;
    }

    public String getPath() {
        logger.fine("Отримано шлях: " + path);
        return path;
    }

    public void setPath(String path) {
        logger.info("Зміна шляху з '" + this.path + "' на '" + path + "'");
        this.path = path;
    }
}