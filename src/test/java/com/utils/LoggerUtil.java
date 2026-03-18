package com.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * LoggerUtil - Centralized logging utility.
 * IMPROVEMENT: Replaces all System.out.println() with structured logging.
 */
public class LoggerUtil {

    private static final Logger logger = LoggerFactory.getLogger(LoggerUtil.class);

    private LoggerUtil() {
        // Utility class - no instantiation
    }

    public static void info(String message) {
        logger.info(message);
    }

    public static void error(String message) {
        logger.error(message);
    }

    public static void warn(String message) {
        logger.warn(message);
    }

    public static void debug(String message) {
        logger.debug(message);
    }
}
