package singleton;

import decorator.Loan;
import factory.LibraryItem;
import java.util.*;
import model.Member;

/** Singleton Pattern: one central library database for the whole application. */
public class LibraryManager {
    private static LibraryManager instance;

    private final Map<String, LibraryItem> items = new LinkedHashMap<>();
    private final Map<String, Member> members = new LinkedHashMap<>();
    private final List<Loan> loans = new ArrayList<>();

    private LibraryManager() {}

    public static synchronized LibraryManager getInstance() {
        if (instance == null) instance = new LibraryManager();
        return instance;
    }

    public void addItem(LibraryItem item) { items.put(item.getId(), item); }
    public void addMember(Member m) { members.put(m.getId(), m); }
    public LibraryItem findItem(String id) { return items.get(id); }
    public Member findMember(String id) { return members.get(id); }
    public Collection<LibraryItem> getAllItems() { return items.values(); }
    public Collection<Member> getAllMembers() { return members.values(); }

    public void addLoan(Loan loan) { loans.add(loan); }

    public Loan removeLoan(Member m, LibraryItem item) {
        for (Iterator<Loan> it = loans.iterator(); it.hasNext();) {
            Loan l = it.next();
            if (l.getMember() == m && l.getItem() == item) { it.remove(); return l; }
        }
        return null;
    }

    public int countLoans(Member m) {
        int c = 0;
        for (Loan l : loans) if (l.getMember() == m) c++;
        return c;
    }
}
