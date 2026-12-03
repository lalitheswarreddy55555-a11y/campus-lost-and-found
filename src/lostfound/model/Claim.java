package lostfound.model;

public class Claim implements Identifiable, Reportable {
    private final String id;
    private String itemId;
    private String claimantId;
    private String proof;
    private ClaimStatus status;
    private String claimDate;
    private String adminRemark;

    public Claim(String id, String itemId, String claimantId, String proof,
                 ClaimStatus status, String claimDate, String adminRemark) {
        this.id = id;
        this.itemId = itemId;
        this.claimantId = claimantId;
        this.proof = proof;
        this.status = status;
        this.claimDate = claimDate;
        this.adminRemark = adminRemark;
    }

    public String getId() { return id; }
    public String getItemId() { return itemId; }
    public void setItemId(String itemId) { this.itemId = itemId; }
    public String getClaimantId() { return claimantId; }
    public void setClaimantId(String claimantId) { this.claimantId = claimantId; }
    public String getProof() { return proof; }
    public void setProof(String proof) { this.proof = proof; }
    public ClaimStatus getStatus() { return status; }
    public void setStatus(ClaimStatus status) { this.status = status; }
    public String getClaimDate() { return claimDate; }
    public void setClaimDate(String claimDate) { this.claimDate = claimDate; }
    public String getAdminRemark() { return adminRemark; }
    public void setAdminRemark(String adminRemark) { this.adminRemark = adminRemark; }

    @Override public String toReportLine() {
        return id + " | " + itemId + " | " + claimantId + " | " + status + " | " + claimDate + " | " + adminRemark;
    }

    @Override public String[] toReportColumns() {
        return new String[]{id, itemId, claimantId, proof, status.getLabel(), claimDate, adminRemark};
    }
}
