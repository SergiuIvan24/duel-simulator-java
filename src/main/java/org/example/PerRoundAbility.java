package org.example;

public class PerRoundAbility implements AbilityStrategy {
    @Override
    public void assignAbility(Character c1, Character c2) {
        updateAbility(c1, c2);
    }

    @Override
    public void updateAbility(Character c1, Character c2) {
        c1.setAbility(AbilityFactory.getRandomAbility());
        c2.setAbility(AbilityFactory.getRandomAbility());
    }
}
