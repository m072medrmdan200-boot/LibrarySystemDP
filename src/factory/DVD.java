package factory;

public class DVD extends LibraryItem {
    private final String duration;
    public DVD(String id, String title, String duration) { super(id, title); this.duration = duration; }
    @Override public String getType() { return "DVD"; }
    @Override public int getLoanDays() { return 3; }
    @Override public String getDetails() { return "Duration: " + duration; }
}
