package model;

import factory.LibraryItem;
import observer.ItemObserver;

/** A library member. Also an Observer (gets notified when a waited-for item is returned). */
public class Member implements ItemObserver {
    private final String id;
    private final String name;
    private boolean active;

    public Member(String id, String name, boolean active) {
        this.id = id;
        this.name = name;
        this.active = active;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    @Override
    public String toString() { return name + (active ? "" : " (inactive)"); }

    @Override
    public void onItemAvailable(LibraryItem item) {
        System.out.println("   [Notification -> " + name + "] \"" + item.getTitle() + "\" is now available!");
    }
}
