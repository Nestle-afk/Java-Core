package com.innowise.skynet.factions;

import com.innowise.skynet.factory.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CyclicBarrier;

public abstract class Faction implements Runnable {
    protected final String name;
    protected final Factory factory;
    protected final CyclicBarrier dayBarrier;
    protected final Map<PartType, Integer> inventory;
    protected int completedRobots = 0;

    public Faction(String name, Factory factory, CyclicBarrier dayBarrier) {
        this.name = name;
        this.factory = factory;
        this.dayBarrier = dayBarrier;
        this.inventory = new HashMap<>();

        for (PartType type : PartType.values()) {
            inventory.put(type, 0);
        }
    }

    @Override
    public void run() {
        try {
            for (int day = 0; day < 100; day++) {
                dayBarrier.await();
                collectParts();
                tryBuildRobots();
                dayBarrier.await();
            }
        } catch (Exception e) {
            Thread.currentThread().interrupt();
        }
    }

    protected void collectParts() {
        List<PartType> parts = factory.takeParts(5);

        for (PartType part : parts) {
            inventory.put(part, inventory.get(part) + 1);
        }

        System.out.println(name + " забрала детали: " + parts);
    }

    protected void tryBuildRobots() {
        while (canBuildRobot()) {
            buildRobot();
        }
    }

    private boolean canBuildRobot() {
        return inventory.get(PartType.HEAD) >= 1 &&
                inventory.get(PartType.TORSO) >= 1 &&
                inventory.get(PartType.HAND) >= 2 &&
                inventory.get(PartType.FEET) >= 2;
    }

    private void buildRobot() {
        inventory.put(PartType.HEAD, inventory.get(PartType.HEAD) - 1);
        inventory.put(PartType.TORSO, inventory.get(PartType.TORSO) - 1);
        inventory.put(PartType.HAND, inventory.get(PartType.HAND) - 2);
        inventory.put(PartType.FEET, inventory.get(PartType.FEET) - 2);
        completedRobots++;
    }

    public String getName() {
        return name;
    }

    public int getCompletedRobots() {
        return completedRobots;
    }

    public Map<PartType, Integer> getInventory() {
        return new HashMap<>(inventory);
    }
}
