package lostfound.model;

public enum Category {
    ELECTRONICS("Electronics"),
    WALLET_PURSE("Wallet / Purse"),
    ID_CARD("ID Card"),
    KEYS("Keys"),
    BOOKS_NOTES("Books / Notes"),
    CLOTHING("Clothing"),
    OTHER("Other");

    private final String label;
    Category(String label) { this.label = label; }
    public String getLabel() { return label; }
    @Override public String toString() { return label; }
}