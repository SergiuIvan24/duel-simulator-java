package org.example;

public interface Ability {
    String getName();
    default boolean tryActivate() {
        return Math.random() <= 0.25;
    }

    default int calculateAttack(int attack) { return attack; }
    default int calculateDamageTaken(int damage) { return damage; }
    default void Health(Character character) {}
}