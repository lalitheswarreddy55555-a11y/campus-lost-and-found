package lostfound.util;

public class CsvUtil {
    public static String escape(String s) {
        return s == null ? "" : s.replace("|", "/").replace("\n", " ");
    }
}