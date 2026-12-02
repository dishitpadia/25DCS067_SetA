package club.model;

public class PremiumMembership extends membership implements Freezable {

    public int freezeDays = 0;

    public PremiumMembership(String name, int months) {
        super(name, months);
    }

    public PremiumMembership(String name) {
        super(name, 1);
    }

    public String type() {
        return "PREMIUM";
    }

    int monthlyFee() {
        return 2500;
    }

    public double totalFee() {
        if (this.months >= 6) {
            return super.totalFee() - (0.1 * super.totalFee());
        }

        else {
            return 2500;
        }
    }

    public void freeze(int days) throws FreezeLimitException {
        
    }

    public String getname() {
        return this.name;
    }

    public int getMaxFreezeDays() {
        return MAX_FREEZE_DAYS;
    }
}