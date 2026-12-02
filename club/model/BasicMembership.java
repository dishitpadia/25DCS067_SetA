package club.model;

public class BasicMembership extends membership {
    public BasicMembership(String name, int months) {
        super(name, months);
    }

    public BasicMembership(String name) {
        super(name, 1);
    }

    public String type() {
        return "BASIC";
    }

    int monthlyFee() {
        return 1000;
    }

    public String getname() {
        return this.name;
    }

}
