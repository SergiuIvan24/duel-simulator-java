package org.example;

public class NuclearAbility implements Ability {
    @Override
    public String getName() {
        return "Nuclear Ability";
    }

    @Override
    public int calculateAttack(int baseAttack) {
        return 9999;
    }
}
