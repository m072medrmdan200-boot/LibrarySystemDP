package proxy;

import decorator.Loan;
import decorator.LoanOption;
import model.Member;

/** Subject interface shared by the real service and its proxy. */
public interface LibraryService {
    Loan borrowItem(Member member, String itemId, LoanOption... options);
    void returnItem(Member member, String itemId);
}
