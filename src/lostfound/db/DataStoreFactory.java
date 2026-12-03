package lostfound.db;

public class DataStoreFactory {
    public static DataStore create() {
        return new FileDataStore();
    }
}