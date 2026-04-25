package org.example;

public class PowerStrike implements Ability {
    @Override
    public String getName() { return "Power Strike"; }

    @Override
    public int calculateAttack(int baseAttack) {
        return (int) (baseAttack * 1.5);
    }
}
