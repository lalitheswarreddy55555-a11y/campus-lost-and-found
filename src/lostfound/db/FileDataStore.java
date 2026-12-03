package lostfound.db;

import lostfound.model.*;
import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Collectors;

public class FileDataStore implements DataStore {
    private final Repository<User> users = new Repository<>();
    private final Repository<Item> items = new Repository<>();
    private final Repository<Claim> claims = new Repository<>();

    private final Path usersFile  = Paths.get("data/users.csv");
    private final Path itemsFile  = Paths.get("data/items.csv");
    private final Path claimsFile = Paths.get("data/claims.csv");

    public FileDataStore() {
        try {
            Files.createDirectories(Paths.get("data"));
            if (Files.exists(usersFile))
                for (String l : Files.readAllLines(usersFile))  { User  u = parseUser(l);  if (u != null) users.add(u); }
            if (Files.exists(itemsFile))
                for (String l : Files.readAllLines(itemsFile))  { Item  i = parseItem(l);  if (i != null) items.add(i); }
            if (Files.exists(claimsFile))
                for (String l : Files.readAllLines(claimsFile)) { Claim c = parseClaim(l); if (c != null) claims.add(c); }
        } catch (IOException e) { throw new RuntimeException("Cannot init file store", e); }
    }

    private void persistUsers()  { try { Files.write(usersFile,  users.getAll().stream().map(this::formatUser).collect(Collectors.toList()));  } catch (IOException e) { throw new RuntimeException(e); } }
    private void persistItems()  { try { Files.write(itemsFile,  items.getAll().stream().map(this::formatItem).collect(Collectors.toList()));  } catch (IOException e) { throw new RuntimeException(e); } }
    private void persistClaims() { try { Files.write(claimsFile, claims.getAll().stream().map(this::formatClaim).collect(Collectors.toList())); } catch (IOException e) { throw new RuntimeException(e); } }

    private String formatUser(User u) {
        String extra = u instanceof Student ? ((Student) u).getRollNumber()
                     : u instanceof Admin   ? ((Admin)   u).getDesignation() : "";
        return String.join("|", u.getId(), u.getRole(), u.getName(), u.getEmail(),
                u.getPasswordHash(), u.getPhone(), extra);
    }
    private User parseUser(String line) {
        String[] p = line.split("\\|", -1); if (p.length < 7) return null;
        if (p[1].equals("STUDENT")) return new Student(p[0], p[2], p[3], p[4], p[5], p[6]);
        return new Admin(p[0], p[2], p[3], p[4], p[5], p[6]);
    }

    private String formatItem(Item i) {
        String extra = i instanceof LostItem  ? String.valueOf(((LostItem) i).getReward())
                     : i instanceof FoundItem ? ((FoundItem) i).getKeptAt() : "";
        return String.join("|", i.getId(), i.getType(), i.getName(), i.getDescription(),
                i.getCategory().name(), i.getLocation(), i.getDate(), i.getReporterId(),
                i.getStatus().name(), extra);
    }
    private Item parseItem(String line) {
        String[] p = line.split("\\|", -1); if (p.length < 10) return null;
        Category c = Category.valueOf(p[4]); ItemStatus s = ItemStatus.valueOf(p[8]);
        if (p[1].equals("LOST"))
            return new LostItem(p[0], p[2], p[3], c, p[5], p[6], p[7], s, Double.parseDouble(p[9]));
        return new FoundItem(p[0], p[2], p[3], c, p[5], p[6], p[7], s, p[9]);
    }

    private String formatClaim(Claim c) {
        return String.join("|", c.getId(), c.getItemId(), c.getClaimantId(), c.getProof(),
                c.getStatus().name(), c.getClaimDate(), c.getAdminRemark());
    }
    private Claim parseClaim(String line) {
        String[] p = line.split("\\|", -1); if (p.length < 7) return null;
        return new Claim(p[0], p[1], p[2], p[3], ClaimStatus.valueOf(p[4]), p[5], p[6]);
    }

    @Override public void saveUser(User user) { users.add(user); persistUsers(); }
    @Override public Optional<User> findUserByEmail(String email) {
        return users.getAll().stream().filter(u -> u.getEmail().equalsIgnoreCase(email)).findFirst();
    }
    @Override public List<User> getAllUsers() { return users.getAll(); }
    @Override public void saveItem(Item item) { items.add(item); persistItems(); }
    @Override public Optional<Item> findItemById(String id) { return items.findById(id); }
    @Override public List<Item> getAllItems() { return items.getAll(); }
    @Override public void updateItem(Item item) { items.removeById(item.getId()); items.add(item); persistItems(); }
    @Override public void deleteItem(String id) { items.removeById(id); deleteClaimsByItemId(id); persistItems(); }
    @Override public void saveClaim(Claim claim) { claims.add(claim); persistClaims(); }
    @Override public Optional<Claim> findClaimById(String id) { return claims.findById(id); }
    @Override public List<Claim> getAllClaims() { return claims.getAll(); }
    @Override public void updateClaim(Claim claim) { claims.removeById(claim.getId()); claims.add(claim); persistClaims(); }
    @Override public void deleteClaimsByItemId(String itemId) {
        claims.getAll().stream().filter(c -> c.getItemId().equals(itemId))
              .map(Claim::getId).toList().forEach(claims::removeById);
        persistClaims();
    }
}