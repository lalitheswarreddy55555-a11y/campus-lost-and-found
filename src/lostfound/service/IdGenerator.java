package lostfound.service;

public class IdGenerator {
    private static int counter = 1000;
    public static synchronized String nextId(String prefix) {
        return prefix + "-" + (++counter);
    }
}