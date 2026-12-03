package lostfound.service;

import lostfound.db.DataStore;
import lostfound.model.*;
import lostfound.util.PasswordUtil;

public class DemoDataSeeder {
    public static void seedIfEmpty(DataStore ds) {
        if (!ds.getAllUsers().isEmpty()) return;

        Admin admin = new Admin("USR-0001", "Security Office", "admin@campus.edu",
                PasswordUtil.createHash("Admin@123"), "000", "Chief Warden");
        Student s1 = new Student("USR-0002", "Rachit Yelisetti", "rachit@campus.edu",
                PasswordUtil.createHash("Student@123"), "111", "2025A7PS0133U");
        Student s2 = new Student("USR-0003", "Priya Nair", "priya@campus.edu",
                PasswordUtil.createHash("Student@123"), "222", "2025A7PS0450U");
        ds.saveUser(admin); ds.saveUser(s1); ds.saveUser(s2);

        ds.saveItem(new LostItem("ITM-0001", "Black leather wallet", "Black wallet with cards",
                Category.WALLET_PURSE, "Main Library, 2nd floor", "2026-11-20",
                s2.getId(), ItemStatus.OPEN, 100));
        ds.saveItem(new FoundItem("ITM-0002", "Leather wallet", "Black wallet found under a study table",
                Category.WALLET_PURSE, "Main Library, 2nd floor", "2026-11-20",
                s1.getId(), ItemStatus.OPEN, "Security Office"));
        ds.saveItem(new LostItem("ITM-0003", "Dell laptop charger", "65W charger, black cable",
                Category.ELECTRONICS, "Block A, Room 112", "2026-11-24",
                s1.getId(), ItemStatus.OPEN, 0));
        ds.saveItem(new FoundItem("ITM-0004", "Laptop charger", "Dell 65W charger, black tape near plug",
                Category.ELECTRONICS, "Block A, Room 112", "2026-11-24",
                s2.getId(), ItemStatus.OPEN, "Security Office"));
        ds.saveItem(new LostItem("ITM-0005", "Blue Hydro Flask bottle", "Blue bottle with stickers",
                Category.OTHER, "Block C, Lab 204", "2026-11-22", s1.getId(), ItemStatus.OPEN, 0));
        ds.saveItem(new FoundItem("ITM-0006", "Student ID card", "ID card of a first-year student",
                Category.ID_CARD, "Parking lot B", "2026-11-25", s2.getId(), ItemStatus.OPEN, "Security Office"));
        ds.saveItem(new LostItem("ITM-0007", "Hostel room keys", "Two keys on a red keychain",
                Category.KEYS, "Sports Complex", "2026-11-25", s1.getId(), ItemStatus.OPEN, 50));
    }
}