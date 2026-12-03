package lostfound.service;

import lostfound.db.DataStore;
import lostfound.model.*;
import lostfound.util.*;
import java.util.*;
import java.util.stream.Collectors;

public class ItemService {
    private final DataStore ds;
    public ItemService(DataStore ds) { this.ds = ds; }

    public LostItem reportLost(String name, String desc, Category cat, String loc,
                               String date, String reporterId, double reward) throws Exception {
        Validator.requireNonEmpty(name, "Item name");
        Validator.requireNonEmpty(desc, "Description");
        LostItem item = new LostItem(IdGenerator.nextId("ITM"), name, desc, cat, loc, date,
                reporterId, ItemStatus.OPEN, reward);
        ds.saveItem(item);
        ActivityLogger.log("Lost item reported: " + item.getId());
        return item;
    }

    public FoundItem reportFound(String name, String desc, Category cat, String loc,
                                 String date, String reporterId, String keptAt) throws Exception {
        Validator.requireNonEmpty(name, "Item name");
        Validator.requireNonEmpty(desc, "Description");
        FoundItem item = new FoundItem(IdGenerator.nextId("ITM"), name, desc, cat, loc, date,
                reporterId, ItemStatus.OPEN, keptAt);
        ds.saveItem(item);
        ActivityLogger.log("Found item reported: " + item.getId());
        return item;
    }

    public List<Item> search(String keyword, String type, Category cat, ItemStatus status) {
        return ds.getAllItems().stream()
                .filter(i -> keyword == null || keyword.isBlank() || i.matches(keyword))
                .filter(i -> "All".equals(type) || i.getType().equals(type))
                .filter(i -> cat == null || i.getCategory() == cat)
                .filter(i -> status == null || i.getStatus() == status)
                .collect(Collectors.toList());
    }

    public List<Item> findMatches(Item lost) {
        Set<String> lostWords = words(lost.getName() + " " + lost.getDescription());
        return ds.getAllItems().stream()
                .filter(i -> i instanceof FoundItem)
                .filter(i -> i.getCategory() == lost.getCategory())
                .filter(i -> {
                    Set<String> fw = words(i.getName() + " " + i.getDescription());
                    fw.retainAll(lostWords);
                    return !fw.isEmpty();
                })
                .collect(Collectors.toList());
    }

    private Set<String> words(String s) {
        return Arrays.stream(s.toLowerCase().split("[^a-z0-9]+"))
                .filter(w -> w.length() > 2).collect(Collectors.toSet());
    }

    public List<Item> itemsOf(String reporterId) {
        return ds.getAllItems().stream()
                .filter(i -> i.getReporterId().equals(reporterId))
                .collect(Collectors.toList());
    }

    public void closeItem(String id) {
        ds.findItemById(id).ifPresent(i -> { i.setStatus(ItemStatus.CLOSED); ds.updateItem(i); });
    }
}