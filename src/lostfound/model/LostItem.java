package lostfound.model;

public class LostItem extends Item {
    private double reward;

    public LostItem(String id, String name, String description, Category category,
                    String location, String date, String reporterId, ItemStatus status, double reward) {
        super(id, name, description, category, location, date, reporterId, status);
        this.reward = reward;
    }

    public double getReward() { return reward; }
    public void setReward(double reward) { this.reward = reward; }

    @Override public String getType() { return "LOST"; }
    @Override public String getExtraDetail() { return reward > 0 ? "Reward: " + reward : "No reward offered"; }
    @Override public boolean isClaimable() { return false; }
}