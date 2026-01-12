package cn.cyanbukkit.areyoudie.common.utils;

import java.util.logging.Level;
import java.util.logging.Logger;

public class LoggerUtil {
    private static Logger logger;

    public static void setLogger(Logger pluginLogger) {
        logger = pluginLogger;
    }

    public static void info(String message) {
        if (logger != null) {
            logger.info("[AreYouDie] " + message);
        } else {
            System.out.println("[AreYouDie] [INFO] " + message);
        }
    }

    public static void error(String message, Throwable t) {
        if (logger != null) {
            logger.log(Level.SEVERE, "[AreYouDie] " + message, t);
        } else {
            System.err.println("[AreYouDie] [ERROR] " + message);
            if (t != null) {
                t.printStackTrace();
            }
        }
    }
}
