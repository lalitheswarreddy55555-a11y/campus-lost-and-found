package lostfound.service;

import lostfound.db.DataStore;
import lostfound.model.*;
import lostfound.util.*;
import lostfound.exceptions.*;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class ClaimService {
    private final DataStore ds;
    public ClaimService(DataStore ds) { this.ds = ds; }

    public Claim submit(String itemId, String claimantId, String proof) throws Exception {
        Item item = ds.findItemById(itemId)
                .orElseThrow(() -> new InvalidInputException("Item not found."));
        if (!item.isClaimable())
            throw new ItemNotAvailableException("This item cannot be claimed.");
        if (item.getReporterId().equals(claimantId))
            throw new ItemNotAvailableException("You cannot claim your own item.");
        Validator.requireMinLength(proof, 15, "Proof of ownership");

        Claim c = new Claim(IdGenerator.nextId("CLM"), itemId, claimantId, proof,
                ClaimStatus.PENDING, LocalDate.now().toString(), "");
        item.setStatus(ItemStatus.CLAIM_PENDING);
        ds.saveClaim(c);
        ds.updateItem(item);
        ActivityLogger.log("Claim submitted: " + c.getId());
        return c;
    }

    public List<Claim> pending() {
        return ds.getAllClaims().stream()
                .filter(c -> c.getStatus() == ClaimStatus.PENDING)
                .collect(Collectors.toList());
    }

    public List<Claim> all() { return ds.getAllClaims(); }

    public void approve(String claimId, String remark) throws Exception {
        Claim c = ds.findClaimById(claimId)
                .orElseThrow(() -> new InvalidInputException("Claim missing."));
        c.setStatus(ClaimStatus.APPROVED); c.setAdminRemark(remark);
        ds.updateClaim(c);
        ds.findItemById(c.getItemId()).ifPresent(i -> { i.setStatus(ItemStatus.RETURNED); ds.updateItem(i); });
        ActivityLogger.log("Claim approved: " + claimId);
    }

    public void reject(String claimId, String remark) throws Exception {
        Validator.requireNonEmpty(remark, "Remark");
        Claim c = ds.findClaimById(claimId)
                .orElseThrow(() -> new InvalidInputException("Claim missing."));
        c.setStatus(ClaimStatus.REJECTED); c.setAdminRemark(remark);
        ds.updateClaim(c);
        ds.findItemById(c.getItemId()).ifPresent(i -> {
            if (i.getStatus() == ItemStatus.CLAIM_PENDING) { i.setStatus(ItemStatus.OPEN); ds.updateItem(i); }
        });
        ActivityLogger.log("Claim rejected: " + claimId);
    }

    public List<Claim> claimsOf(String userId) {
        return ds.getAllClaims().stream()
                .filter(c -> c.getClaimantId().equals(userId))
                .collect(Collectors.toList());
    }
}