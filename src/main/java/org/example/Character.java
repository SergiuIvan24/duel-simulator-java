package org.example;

public class Character {
    private final String name;
    private int health = 100;
    private final int baseAttack;
    private final int baseDefense;
    private Ability currentAbility;

    public Character(String name, int attack, int defense) {
        this.name = name;
        this.baseAttack = attack;
        this.baseDefense = defense;
    }

    public String getName() { return name; }
    public int getHealth() { return health; }
    public int getBaseAttack() { return baseAttack; }
    public int getBaseDefense() { return baseDefense; }
    public Ability getCurrentAbility() { return currentAbility; }

    public void setAbility(Ability ability) { this.currentAbility = ability; }
    public void takeDamage(int damage) { this.health = Math.max(0, this.health - damage); }
    public void heal(int amount) { this.health += amount; }
    public boolean isAlive() { return this.health > 0; }
}
