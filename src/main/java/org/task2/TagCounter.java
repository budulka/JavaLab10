package org.task2;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;

import java.io.IOException;
import java.net.URL;
import java.util.*;
import java.util.logging.*;

public class TagCounter {
    private static final Logger logger = LoggerSetup.getLogger(TagCounter.class);


    public static HashMap<String, Integer> countTags(URL url) throws Exception {
        logger.info("Початок підрахунку тегів для URL: " + url);
        HashMap<String, Integer> counted = new HashMap<>();

        try {
            Document doc = Jsoup.connect(url.toString())
                    .userAgent("Mozilla/5.0")
                    .get();

            logger.fine("Успішно завантажено документ");

            int totalElements = 0;
            for (Element element : doc.getAllElements()) {
                if (element.tagName().equals("#root") || element.tagName().equals("#document")) {
                    continue;
                }
                String tag = "<" + element.tagName() + ">";
                counted.put(tag, counted.getOrDefault(tag, 0) + 1);
                totalElements++;
            }

            logger.info("Знайдено унікальних тегів: " + counted.size());
            logger.info("Всього елементів: " + totalElements);

        } catch (IOException e) {
            logger.severe("Помилка при завантаженні URL: " + e.getMessage());
            throw e;
        }

        return counted;
    }

    public static void sortTags(URL url) throws Exception {
        logger.info("Початок сортування тегів для URL: " + url);

        try {
            HashMap<String, Integer> counted = countTags(url);

            List<Map.Entry<String, Integer>> list = new ArrayList<>(counted.entrySet());
            list.sort(Map.Entry.comparingByValue());
            list = list.reversed();

            logger.info("Результати підрахунку (відсортовано за кількістю):");
            System.out.println("\n=== Результати підрахунку тегів ===");

            for (Map.Entry<String, Integer> entry : list) {
                String result = entry.getKey() + " -> " + entry.getValue();
                System.out.println(result);
                logger.fine(result);
            }

            logger.info("Сортування завершено успішно");

        } catch (Exception e) {
            logger.severe("Критична помилка при сортуванні тегів: " + e.getMessage());
            throw e;
        }
    }
}