package com.orgmf.util;

public class Logger {
    private static final String RESET = "\u001B[0m";
    private static final String RED = "\u001B[31m";
    private static final String GREEN = "\u001B[32m";
    private static final String YELLOW = "\u001B[33m";
    private static final String BLUE = "\u001B[34m";
    private static final String CYAN = "\u001B[36m";
    private static boolean colorEnabled = true;
    public static void info(String message) {
        System.out.println(message);
    }
    public static void success(String message) {
        if (colorEnabled) {
            System.out.println(GREEN + message + RESET);
        } else {
            System.out.println(message);
        }
    }
    public static void error(String message) {
        if (colorEnabled) {
            System.err.println(RED + "ERROR: " + message + RESET);
        } else {
            System.err.println("ERROR: " + message);
        }
    }
    public static void warning(String message) {
        if (colorEnabled) {
            System.out.println(YELLOW + "WARNING: " + message + RESET);
        } else {
            System.out.println("WARNING: " + message);
        }
    }
    public static void category(String message) {
        if (colorEnabled) {
            System.out.println(CYAN + message + RESET);
        } else {
            System.out.println(message);
        }
    }
    public static void file(String message) {
        if (colorEnabled) {
            System.out.println(BLUE + message + RESET);
        } else {
            System.out.println(message);
        }
    }
    public static void setColorEnabled(boolean enabled) {
        colorEnabled = enabled;
    }
}
