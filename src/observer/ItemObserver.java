package observer;

import factory.LibraryItem;

/** Observer: anyone who wants to be told when an item becomes available. */
public interface ItemObserver {
    void onItemAvailable(LibraryItem item);
}
