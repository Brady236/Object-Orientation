public class DateOfBirth {
    private final int month;
    private final int day;
    private final int year;

    public DateOfBirth(int month, int day, int year) {
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("Month must be between 1 and 12.");
        }
        if (day < 1 || day > 31) {
            throw new IllegalArgumentException("Day must be between 1 and 31.");
        }
        if (year < 1900 || year > 2026) {
            throw new IllegalArgumentException("Year must be a valid birth year.");
        }

        this.month = month;
        this.day = day;
        this.year = year;
    }

    public int getMonth() {
        return month;
    }

    public int getDay() {
        return day;
    }

    public int getYear() {
        return year;
    }

    public String toFormattedString() {
        return String.format("%02d/%02d/%04d", month, day, year);
    }

    @Override
    public String toString() {
        return toFormattedString();
    }
}