package org.example;

public class SecondWind implements Ability {
    @Override
    public String getName() { return "Second Wind"; }

    @Override
    public void Health(Character character) {
        if (character.getHealth() < 30) {
            character.heal(5);
        }
    }
}
