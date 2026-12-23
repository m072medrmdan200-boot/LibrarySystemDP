package proxy;

import decorator.Loan;
import decorator.LoanOption;
import model.Member;
import singleton.LibraryManager;

/** Protection Proxy: checks membership status and loan limit, and logs every call. */
public class LibraryServiceProxy implements LibraryService {
    private static final int MAX_LOANS = 3;
    private final LibraryService real = new RealLibraryService();

    @Override
    public Loan borrowItem(Member member, String itemId, LoanOption... options) {
        System.out.println("[LOG] " + member.getName() + " requests to borrow " + itemId);
        if (!member.isActive())
            throw new SecurityException("Access denied: membership of " + member.getName() + " is inactive.");
        if (LibraryManager.getInstance().countLoans(member) >= MAX_LOANS)
            throw new SecurityException("Access denied: " + member.getName()
                    + " reached the limit of " + MAX_LOANS + " loans.");
        return real.borrowItem(member, itemId, options);
    }

    @Override
    public void returnItem(Member member, String itemId) {
        System.out.println("[LOG] " + member.getName() + " returns " + itemId);
        real.returnItem(member, itemId);
    }
}
