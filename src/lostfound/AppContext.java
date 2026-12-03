package lostfound;

import lostfound.db.*;
import lostfound.service.*;
import lostfound.model.User;

public class AppContext {
    private final DataStore dataStore = DataStoreFactory.create();
    private final AuthService auth;
    private final ItemService items;
    private final ClaimService claims;
    private User currentUser;

    public AppContext() {
        DemoDataSeeder.seedIfEmpty(dataStore);
        this.auth   = new AuthService(dataStore);
        this.items  = new ItemService(dataStore);
        this.claims = new ClaimService(dataStore);
    }

    public DataStore dataStore() { return dataStore; }
    public AuthService auth()   { return auth; }
    public ItemService items()  { return items; }
    public ClaimService claims(){ return claims; }
    public User getCurrentUser() { return currentUser; }
    public void setCurrentUser(User u) { this.currentUser = u; }
}