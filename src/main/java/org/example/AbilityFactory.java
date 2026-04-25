package org.example;

import java.util.Random;

public class AbilityFactory {
    private static final Random random = new Random();

    public static Ability getRandomAbility() {
        int choice = random.nextInt(3);
        return switch (choice) {
            case 0 -> new DamageReduction();
            case 1 -> new PowerStrike();
            case 2 -> new SecondWind();
            //case 3 -> new NuclearAbility();
            default -> throw new IllegalStateException("Unexpected value: " + choice);
        };
    }
}
