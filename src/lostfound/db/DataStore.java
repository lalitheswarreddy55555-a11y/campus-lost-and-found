package lostfound.db;

import lostfound.model.*;
import java.util.List;
import java.util.Optional;

public interface DataStore {
    void saveUser(User user);
    Optional<User> findUserByEmail(String email);
    List<User> getAllUsers();

    void saveItem(Item item);
    Optional<Item> findItemById(String id);
    List<Item> getAllItems();
    void updateItem(Item item);
    void deleteItem(String id);

    void saveClaim(Claim claim);
    Optional<Claim> findClaimById(String id);
    List<Claim> getAllClaims();
    void updateClaim(Claim claim);
    void deleteClaimsByItemId(String itemId);
}