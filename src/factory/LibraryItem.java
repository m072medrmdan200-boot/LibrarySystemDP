package factory;

import java.util.ArrayList;
import java.util.List;
import observer.ItemObserver;

/** Product of the Factory + Subject of the Observer pattern. */
public abstract class LibraryItem {
    private final String id;
    private final String title;
    private boolean available = true;
    private final List<ItemObserver> observers = new ArrayList<>();

    protected LibraryItem(String id, String title) {
        this.id = id;
        this.title = title;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public boolean isAvailable() { return available; }

    public abstract String getType();
    public abstract int getLoanDays();
    public abstract String getDetails();

    // ---- Observer (Subject) ----
    public void addObserver(ItemObserver o) {
        if (!observers.contains(o)) observers.add(o);
    }

    public void removeObserver(ItemObserver o) { observers.remove(o); }

    private void notifyObservers() {
        List<ItemObserver> copy = new ArrayList<>(observers);
        observers.clear();
        for (ItemObserver o : copy) o.onItemAvailable(this);
    }

    public void setAvailable(boolean available) {
        boolean wasUnavailable = !this.available;
        this.available = available;
        if (wasUnavailable && available) notifyObservers();
    }

    @Override
    public String toString() {
        return getType() + " [" + id + "] " + title + " (" + getDetails() + ")"
                + (available ? "" : " - BORROWED");
    }
}
