package org.example;

import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

class ScoreBoard {
    private int p1Wins = 0;
    private int p2Wins = 0;

    public synchronized void addP1Win() {
        p1Wins++;
    }

    public synchronized void addP2Win() {
        p2Wins++;
    }

    public int getP1Wins() { return p1Wins; }
    public int getP2Wins() { return p2Wins; }
}

public class Main {
    public static void main(String[] args) {

        AbilityStrategy strategy;

        if (args.length > 0 && args[0].equalsIgnoreCase("fixed")) {
            strategy = new FixedAbility();
        } else {
            strategy = new PerRoundAbility();
        }


        int totalSimulations = 1000;

        ScoreBoard scoreBoard = new ScoreBoard();

        int cores =  Runtime.getRuntime().availableProcessors();
        ExecutorService executor = Executors.newFixedThreadPool(cores);

        for (int i = 0; i < totalSimulations; i++) {

            Runnable simulationTask = new Runnable() {
                @Override
                public void run() {
                    Random threadRandom = new Random();

                    int currentP1Attack = threadRandom.nextInt(6) + 15;
                    int currentP1Defense = threadRandom.nextInt(6) + 10;
                    int currentP2Attack = threadRandom.nextInt(6) + 15;
                    int currentP2Defense = threadRandom.nextInt(6) + 10;

                    Character c1 = new Character("Ionel", currentP1Attack, currentP1Defense);
                    Character c2 = new Character("Ion", currentP2Attack, currentP2Defense);

                    Joc duel = new Joc(c1, c2, strategy, false);

                    Character winner = duel.play();

                    if (winner == c1) {
                        scoreBoard.addP1Win();
                    } else {
                        scoreBoard.addP2Win();
                    }
                }
            };

            executor.submit(simulationTask);
        }

        executor.shutdown();
        try {
            if (!executor.awaitTermination(1, TimeUnit.MINUTES)) {
                System.err.println("Dureaza prea mult");
            }
        } catch (InterruptedException e) {
            System.err.println("S-a intrerupt asteptarea");
            Thread.currentThread().interrupt();
        }

        double p1WinRate = (scoreBoard.getP1Wins() * 100.0) / totalSimulations;
        double p2WinRate = (scoreBoard.getP2Wins() * 100.0) / totalSimulations;

        System.out.println("\nREZULTATE");
        System.out.printf("Ionel: %.1f%% win rate (%d victorii)%n", p1WinRate, scoreBoard.getP1Wins());
        System.out.printf("Ion: %.1f%% win rate (%d victorii)%n", p2WinRate, scoreBoard.getP2Wins());
    }
}