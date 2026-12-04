public class Dvd extends LibraryItem {
    private final int DurationMinutes;

    public Dvd(String title, String id, int durationMinutes) {
        super(id, title);
        this.DurationMinutes = durationMinutes;
    }

    @Override
    public int getLoanPeriodDays() {
        return 3;
    }

    @Override
    public String toString() {
        return super.toString() + "DVD has a duration of " + DurationMinutes + " minutes";
    }
}
