package lostfound.util;

import java.io.*;
import java.time.LocalDateTime;

public class ActivityLogger {
    private static final String FILE = "data/activity_log.txt";

    public static synchronized void log(String message) {
        try {
            new File("data").mkdirs();
            try (PrintWriter out = new PrintWriter(new FileWriter(FILE, true))) {
                out.println(LocalDateTime.now() + " - " + message);
            }
        } catch (IOException ignored) { }
    }
}