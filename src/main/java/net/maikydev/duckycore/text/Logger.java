package net.maikydev.duckycore.text;

import net.maikydev.duckycore.DuckyCore;

public enum Logger {
    FAIL,
    INFO,
    DEBUG;

    final String ANSI_RESET = "\u001B[0m";
    final String ANSI_BLACK = "\u001B[30m";
    final String ANSI_RED = "\u001B[31m";
    final String ANSI_GREEN = "\u001B[32m";
    final String ANSI_YELLOW = "\u001B[33m";
    final String ANSI_BLUE = "\u001B[34m";
    final String ANSI_PURPLE = "\u001B[35m";
    final String ANSI_CYAN = "\u001B[36m";
    final String ANSI_WHITE = "\u001B[37m";

    public void log(String message) {
        switch (this) {
            case FAIL:
                System.out.println(ANSI_RED + "[ERROR] " + message + ANSI_RESET);
                break;
            case INFO:
                System.out.println(ANSI_WHITE + "[INFO] " + message + ANSI_RESET);
                break;
            case DEBUG:
                if (DuckyCore.LIB.isAllowDebug())
                    System.out.println(ANSI_PURPLE + "[DEBUG] " + message + ANSI_RESET);
                break;
        }
    }

}
