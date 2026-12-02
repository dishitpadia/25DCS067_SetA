package club.model;

public abstract class membership {
    final protected String ID;
    final protected String name;
    int months;

    static int count = 0;

    public membership(String name, int months) throws MonthsInvalidException {
        this.name = name;

        if(months <= 0 || months > 24) {
            throw new MonthsInvalidException("Rejected: Invalid duration: " + months + " (allowed 1 to 24)");
        }

        this.months = months;

        count++;

        this.ID = "FC00" + String.valueOf(count);

        System.out.println("Created: " + this.ID + " " + this.name + " " + this.months + " month(s) Rs. " + this.totalFee());
    }

    public membership(String name) {
        this(name, 1);
    }

    abstract public String type();

    abstract int monthlyFee();

    public double totalFee() {
        return this.months * this.monthlyFee();
    }

    String receipt() {
        return this.ID + " " + this.name + " " + this.type() + " " + this.months + " month(s) "
                + " Rs. " + this.totalFee();
    }

    public static int getCreated() {
        return count;
    }

    public String getname() {
        return this.name;
    }
}
