package club.app;

import club.model.*;

public class Main {

    public static void main(String[] args) {

        membership[] members = { new BasicMembership("Asha", 3),
                new BasicMembership("Ravi"), new PremiumMembership("Meera", 6),
                new PremiumMembership("Karan", 12)
        };

        try {
            BasicMembership BasicMember = new BasicMembership("Tina", 0);
        } catch (MonthsInvalidException e) {
            System.out.println(e.getMessage());
        }

        if (members[2] instanceof Freezable) {
            PremiumMembership freezeRequest = (PremiumMembership) members[2];

            int days = 20;

            if ((freezeRequest.freezeDays + days) <= 30) {
                freezeRequest.freezeDays += days;
                freezeRequest.freeze(days);

                System.out.println(freezeRequest.getname() + ": frozen " + days + " days");
            }

            else {
                try {

                    throw new FreezeLimitException(
                            freezeRequest.getname() + ": Freeze limit exceeded: only "
                                    + (freezeRequest.getMaxFreezeDays() - freezeRequest.freezeDays) + " days left");
                } catch (FreezeLimitException e) {
                    System.out.println(e.getMessage());
                }
            }

        } else {
            try {
                throw new NotFreezableException(
                        members[2].getname() + ": freezing not available for " + members[2].type());
            } catch (NotFreezableException e) {
                System.out.println(e.getMessage());
            }
        }

        if (members[2] instanceof Freezable) {
            PremiumMembership freezeRequest = (PremiumMembership) members[2];

            int days = 15;

            if ((freezeRequest.freezeDays + days) <= 30) {
                freezeRequest.freezeDays += days;
                freezeRequest.freeze(days);

                System.out.println(freezeRequest.getname() + ": frozen " + days + " days");
            }

            else {
                try {

                    throw new FreezeLimitException(
                            freezeRequest.getname() + ": Freeze limit exceeded: only "
                                    + (freezeRequest.getMaxFreezeDays() - freezeRequest.freezeDays) + " days left");
                } catch (FreezeLimitException e) {
                    System.out.println(e.getMessage());
                }
            }

        } else {
            try {
                throw new NotFreezableException(
                        members[2].getname() + ": freezing not available for " + members[2].type());
            } catch (NotFreezableException e) {
                System.out.println(e.getMessage());
            }
        }

        if (members[3] instanceof Freezable) {
            PremiumMembership freezeRequest = (PremiumMembership) members[3];

            int days = 30;

            if ((freezeRequest.freezeDays + days) <= 30) {
                freezeRequest.freezeDays += days;
                freezeRequest.freeze(days);

                System.out.println(freezeRequest.getname() + ": frozen " + days + " days");
            }

            else {
                try {
                    throw new FreezeLimitException(
                            freezeRequest.getname() + ": Freeze limit exceeded: only "
                                    + (freezeRequest.getMaxFreezeDays() - freezeRequest.freezeDays) + " days left");
                } catch (FreezeLimitException e) {
                    System.out.println(e.getMessage());
                }
            }

        } else {
            try {
                throw new NotFreezableException(
                        members[3].getname() + ": freezing not available for " + members[3].type());
            } catch (NotFreezableException e) {
                System.out.println(e.getMessage());
            }
        }

        if (members[0] instanceof Freezable) {
            PremiumMembership freezeRequest = (PremiumMembership) members[0];

            int days = 10;

            if ((freezeRequest.freezeDays + days) <= 30) {
                freezeRequest.freezeDays += days;
                freezeRequest.freeze(days);

                System.out.println(freezeRequest.getname() + ": frozen " + days + " days");
            }

            else {

                try {

                    throw new FreezeLimitException(
                            freezeRequest.getname() + ": Freeze limit exceeded: only "
                                    + (freezeRequest.getMaxFreezeDays() - freezeRequest.freezeDays) + " days left");
                } catch (FreezeLimitException e) {
                    System.out.println(e.getMessage());
                }
            }

        } else {

            try {
                throw new NotFreezableException(
                        members[0].getname() + ": freezing not available for " + members[0].type());
            } catch (NotFreezableException e) {
                System.out.println(e.getMessage());
            }
        }

        double totalFee = 0;

        System.out.println("Total members: " + membership.getCreated());

        for (int i = 0; i < 4; i++) {
            totalFee += members[i].totalFee();
        }

        System.out.println("Total fees: Rs. " + totalFee);

    }
}
