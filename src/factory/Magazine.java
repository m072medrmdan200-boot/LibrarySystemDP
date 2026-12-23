package factory;

public class Magazine extends LibraryItem {
    private final String issue;
    public Magazine(String id, String title, String issue) { super(id, title); this.issue = issue; }
    @Override public String getType() { return "Magazine"; }
    @Override public int getLoanDays() { return 7; }
    @Override public String getDetails() { return "Issue: " + issue; }
}
