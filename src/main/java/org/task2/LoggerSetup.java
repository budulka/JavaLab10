package org.task2;

import java.io.IOException;
import java.util.logging.*;

public class LoggerSetup {
    private static boolean initialized = false;

    public static synchronized void init() {
        if (initialized) return;

        try {
            LogManager.getLogManager().reset();

            FileHandler fileHandler = new FileHandler("application.log", true);
            fileHandler.setFormatter(new SimpleFormatter());

            ConsoleHandler consoleHandler = new ConsoleHandler();
            consoleHandler.setLevel(Level.INFO);

            Logger rootLogger = Logger.getLogger("");
            rootLogger.addHandler(fileHandler);
            rootLogger.addHandler(consoleHandler);
            rootLogger.setLevel(Level.ALL);

            initialized = true;

        } catch (IOException e) {
            System.err.println("Помилка ініціалізації логування: " + e.getMessage());
        }
    }

    public static Logger getLogger(Class<?> clazz) {
        init();
        return Logger.getLogger(clazz.getName());
    }

}
