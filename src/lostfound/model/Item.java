package lostfound.model;

import java.util.Locale;

public abstract class Item implements Identifiable, Searchable, Reportable {
    private final String id;
    private String name;
    private String description;
    private Category category;
    private String location;
    private String date;
    private String reporterId;
    private ItemStatus status;

    public Item(String id, String name, String description, Category category,
                String location, String date, String reporterId, ItemStatus status) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.category = category;
        this.location = location;
        this.date = date;
        this.reporterId = reporterId;
        this.status = status;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public String getReporterId() { return reporterId; }
    public void setReporterId(String reporterId) { this.reporterId = reporterId; }
    public ItemStatus getStatus() { return status; }
    public void setStatus(ItemStatus status) { this.status = status; }

    public abstract String getType();
    public abstract String getExtraDetail();
    public abstract boolean isClaimable();

    @Override public boolean matches(String keyword) {
        if (keyword == null || keyword.isBlank()) return true;
        String k = keyword.toLowerCase(Locale.ROOT);
        return name.toLowerCase(Locale.ROOT).contains(k)
                || description.toLowerCase(Locale.ROOT).contains(k)
                || category.getLabel().toLowerCase(Locale.ROOT).contains(k)
                || location.toLowerCase(Locale.ROOT).contains(k);
    }

    @Override public String toReportLine() {
        return id + " | " + getType() + " | " + name + " | " + category + " | " + location + " | " + date + " | " + status;
    }

    @Override public String[] toReportColumns() {
        return new String[]{id, getType(), name, category.getLabel(), location, date, status.getLabel(), reporterId};
    }
}