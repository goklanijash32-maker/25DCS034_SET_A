package club.app;

import club.model.BasicMembership;
import club.model.FreezeLimitException;
import club.model.Freezable;
import club.model.InvalidDurationException;
import club.model.Membership;
import club.model.PremiumMembership;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Membership[] memberships = new Membership[4];

        memberships[0] = new BasicMembership("Asha", 3);
        System.out.println("Created: " + memberships[0].receipt());

        memberships[1] = new BasicMembership("Ravi");
        System.out.println("Created: " + memberships[1].receipt());

        memberships[2] = new PremiumMembership("Meera", 6);
        System.out.println("Created: " + memberships[2].receipt());

        memberships[3] = new PremiumMembership("Karan", 12);
        System.out.println("Created: " + memberships[3].receipt());

        try {
            new BasicMembership("Tina", 0);
        } catch (InvalidDurationException exception) {
            System.out.println("Rejected: " + exception.getMessage());
        }

        if (memberships[2] instanceof Freezable) {
            Freezable member = (Freezable) memberships[2];
            try {
                member.freeze(20);
                System.out.println(memberships[2].getName() + ": frozen "
                    + member.getFrozenDays() + " day(s)");
            } catch (FreezeLimitException exception) {
                System.out.println(memberships[2].getName() + ": "
                    + exception.getMessage());
            }
        } else {
            System.out.println(memberships[2].getName()
                + ": freezing not available for " + memberships[2].type());
        }

        if (memberships[2] instanceof Freezable) {
            Freezable member = (Freezable) memberships[2];
            try {
                member.freeze(15);
                System.out.println(memberships[2].getName() + ": frozen "
                    + member.getFrozenDays() + " day(s)");
            } catch (FreezeLimitException exception) {
                System.out.println(memberships[2].getName() + ": "
                    + exception.getMessage());
            }
        } else {
            System.out.println(memberships[2].getName()
                + ": freezing not available for " + memberships[2].type());
        }

        if (memberships[3] instanceof Freezable) {
            Freezable member = (Freezable) memberships[3];
            try {
                member.freeze(30);
                System.out.println(memberships[3].getName() + ": frozen "
                    + member.getFrozenDays() + " day(s)");
            } catch (FreezeLimitException exception) {
                System.out.println(memberships[3].getName() + ": "
                    + exception.getMessage());
            }
        } else {
            System.out.println(memberships[3].getName()
                + ": freezing not available for " + memberships[3].type());
        }

        if (memberships[0] instanceof Freezable) {
            Freezable member = (Freezable) memberships[0];
            try {
                member.freeze(10);
                System.out.println(memberships[0].getName() + ": frozen "
                    + member.getFrozenDays() + " day(s)");
            } catch (FreezeLimitException exception) {
                System.out.println(memberships[0].getName() + ": "
                    + exception.getMessage());
            }
        } else {
            System.out.println(memberships[0].getName()
                + ": freezing not available for " + memberships[0].type());
        }

        double total = 0.0;
        for (Membership membership : memberships) {
            total += membership.totalFee();
        }

        System.out.println("Memberships created: " + Membership.getCreated());
        System.out.println("Total fees: Rs. " + String.format(Locale.US, "%.2f", total));
    }
}
