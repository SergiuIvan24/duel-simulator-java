package org.example;

import java.util.Random;

public class Joc {
    private final Character p1;
    private final Character p2;
    private final AbilityStrategy strategy;
    private final Random random = new Random();
    private final boolean silentMode;

    public Joc(Character p1, Character p2, AbilityStrategy strategy, boolean silentMode) {
        this.p1 = p1;
        this.p2 = p2;
        this.strategy = strategy;
        this.silentMode = silentMode;
    }

    private void log(String message) {
        if (!silentMode) {
            System.out.println(message);
        }
    }

    public Character play() {
        log(p1.getName() + ": attack = " + p1.getBaseAttack() + ", defense = " + p1.getBaseDefense());
        log(p2.getName() + ": attack = " + p2.getBaseAttack() + ", defense = " + p2.getBaseDefense());
        log("");

        strategy.assignAbility(p1, p2);

        int round = 1;
        Character attacker = random.nextBoolean() ? p1 : p2;
        Character defender = (attacker == p1) ? p2 : p1;

        while (p1.isAlive() && p2.isAlive()) {
            log("Round " + round + ":");
            strategy.updateAbility(p1, p2);

            executeTurn(attacker, defender);

            if (!defender.isAlive()) {
                break;
            }

            Character temp = attacker;
            attacker = defender;
            defender = temp;
            round++;
        }

        Character winner = p1.isAlive() ? p1 : p2;
        log("");
        log(winner.getName() + " won!");
        log("");

        return winner;
    }

    private void executeTurn(Character attacker, Character defender) {
        log(attacker.getName() + " attacks");

        Ability attackerAbility = attacker.getCurrentAbility();
        Ability defenderAbility = defender.getCurrentAbility();

        int finalAttack = attacker.getBaseAttack();
        boolean attackerAbilityActivated = attackerAbility.tryActivate();

        if (attackerAbilityActivated) {
            finalAttack = attackerAbility.calculateAttack(finalAttack);
            if (finalAttack != attacker.getBaseAttack()) {
                log(attacker.getName() + " activates " + attackerAbility.getName());
            }
        }

        int incomingDamage = Math.max(0, finalAttack - defender.getBaseDefense());

        boolean defenderAbilityActivated = defenderAbility.tryActivate();
        if (defenderAbilityActivated) {
            int reducedDamage = defenderAbility.calculateDamageTaken(incomingDamage);
            if (reducedDamage != incomingDamage) {
                log(defender.getName() + " activates " + defenderAbility.getName());
                incomingDamage = reducedDamage;
            }
        }

        if (!attackerAbilityActivated && !defenderAbilityActivated) {
            log("No ability activated");
        }

        defender.takeDamage(incomingDamage);

        if (defenderAbilityActivated) {
            int healthBefore = defender.getHealth();
            defenderAbility.Health(defender);

            if (defender.getHealth() > healthBefore) {
                log(defender.getName() + " activates " + defenderAbility.getName());
            }
        }

        log(defender.getName() + " has " + defender.getHealth() + " health");
        log("");
    }
}