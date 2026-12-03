package lostfound.model;

public class FoundItem extends Item {
    private String keptAt;

    public FoundItem(String id, String name, String description, Category category,
                     String location, String date, String reporterId, ItemStatus status, String keptAt) {
        super(id, name, description, category, location, date, reporterId, status);
        this.keptAt = keptAt;
    }

    public String getKeptAt() { return keptAt; }
    public void setKeptAt(String keptAt) { this.keptAt = keptAt; }

    @Override public String getType() { return "FOUND"; }
    @Override public String getExtraDetail() { return "Kept at: " + keptAt; }
    @Override public boolean isClaimable() { return getStatus() == ItemStatus.OPEN; }
}