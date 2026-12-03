package lostfound.model;

public enum ItemStatus {
    OPEN("Open"),
    CLAIM_PENDING("Claim Pending"),
    RETURNED("Returned"),
    CLOSED("Closed");

    private final String label;
    ItemStatus(String label) { this.label = label; }
    public String getLabel() { return label; }
    @Override public String toString() { return label; }
}