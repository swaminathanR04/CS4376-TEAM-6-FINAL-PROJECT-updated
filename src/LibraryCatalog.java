import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class LibraryCatalog {
    private final Map<String, LibraryItem> items = new LinkedHashMap<>();

    public void addItem(LibraryItem item) {
        if (items.containsKey(item.getItemID())) throw new IllegalArgumentException("Duplicate item ID.");
        items.put(item.getItemID(), item);
    }
    public LibraryItem findItem(String itemID) { return items.get(itemID); }
    public ItemCopy findAvailableCopy(String itemID) {
        LibraryItem item = findItem(itemID);
        if (item == null) return null;
        for (ItemCopy copy : item.getCopies()) if (copy.isAvailable()) return copy;
        return null;
    }
    public List<LibraryItem> searchCatalog(String criteria) {
        List<LibraryItem> results = new ArrayList<>();
        String search = criteria.toLowerCase().trim();
        for (LibraryItem item : items.values()) {
            if (item.getTitle().toLowerCase().contains(search)
                    || item.getAuthor().toLowerCase().contains(search)
                    || item.getItemID().toLowerCase().contains(search)) results.add(item);
        }
        return results;
    }
    public Collection<LibraryItem> getItems() { return items.values(); }
}
