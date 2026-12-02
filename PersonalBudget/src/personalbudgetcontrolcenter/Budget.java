package personalbudgetcontrolcenter;

public class Budget {

    private String category;
    private int month;
    private int year;
    private double amount;

    public Budget(String category, int month,
                  int year, double amount) {

        this.category = category;
        this.month = month;
        this.year = year;
        this.amount = amount;
    }

    public String getCategory() {
        return category;
    }

    public int getMonth() {
        return month;
    }

    public int getYear() {
        return year;
    }

    public double getAmount() {
        return amount;
    }
}
