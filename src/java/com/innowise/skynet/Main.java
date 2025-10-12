package com.innowise.skynet;

import com.innowise.skynet.factions.*;
import com.innowise.skynet.factory.*;

import java.util.Map;
import java.util.concurrent.CyclicBarrier;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        CyclicBarrier dayBarrier = new CyclicBarrier(3);

        Factory factory = new Factory(dayBarrier);
        Faction world = new WorldFaction(factory, dayBarrier);
        Faction wednesday = new WednesdayFaction(factory, dayBarrier);

        Thread factoryThread = new Thread(factory);
        Thread worldThread = new Thread(world);
        Thread wednesdayThread = new Thread(wednesday);

        factoryThread.start();
        worldThread.start();
        wednesdayThread.start();

        factoryThread.join();
        worldThread.join();
        wednesdayThread.join();

        printResults(world, wednesday);
        determineWinner(world, wednesday);
    }

    private static void printResults(Faction world, Faction wednesday) {
        System.out.println("=== РЕЗУЛЬТАТЫ СИМУЛЯЦИИ ===");

        printFactionStatus(world);
        printFactionStatus(wednesday);
    }

    private static void printFactionStatus(Faction faction) {
        System.out.println("\nФракция " + faction.getName() + ":");
        System.out.println("  Собрано роботов: " + faction.getCompletedRobots());
        System.out.println("  Остатки деталей в инвентаре:");
        Map<PartType, Integer> inventory = faction.getInventory();
        for (Map.Entry<PartType, Integer> entry : inventory.entrySet()) {
            System.out.println("    " + entry.getKey() + ": " + entry.getValue());
        }
    }

    private static void determineWinner(Faction world, Faction wednesday) {
        System.out.println("\n=== ПОБЕДИТЕЛЬ ===");

        int worldRobots = world.getCompletedRobots();
        int wednesdayRobots = wednesday.getCompletedRobots();

        if (worldRobots > wednesdayRobots) {
            System.out.println("Фракция World побеждает с " + worldRobots + " роботами!");
        } else if (wednesdayRobots > worldRobots) {
            System.out.println("Фракция Wednesday побеждает с " + wednesdayRobots + " роботами!");
        } else {
            System.out.println("Ничья! Обе фракции собрали по " + worldRobots + " роботов.");
        }
    }
}