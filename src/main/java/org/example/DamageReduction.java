package org.example;

public class DamageReduction implements Ability {
    @Override
    public String getName() { return "Damage Reduction"; }

    @Override
    public int calculateDamageTaken(int incomingDamage) {
        return incomingDamage / 2;
    }
}
