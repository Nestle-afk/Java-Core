package com.innowise.skynet.factory;

import java.util.*;
import java.util.concurrent.CyclicBarrier;

public class Factory implements Runnable {
    private final List<PartType> dailyProduction = new ArrayList<>();
    private final Random random = new Random();
    private final CyclicBarrier dayBarrier;
    private int currentDay = 0;

    public Factory(CyclicBarrier dayBarrier) {
        this.dayBarrier = dayBarrier;
    }

    @Override
    public void run() {
        try {
            for (currentDay = 1; currentDay <= 100; currentDay++) {
                produceParts();
                dayBarrier.await();
                dayBarrier.await();
            }
        } catch (Exception e) {
            Thread.currentThread().interrupt();
        }
    }

    private void produceParts() {
        dailyProduction.clear();
        int partsCount = random.nextInt(11);
        for (int i = 0; i < partsCount; i++) {
            PartType type = PartType.values()[random.nextInt(PartType.values().length)];
            dailyProduction.add(type);
        }
        System.out.println("День " + currentDay + ": Произведено " + dailyProduction.size() + " деталей: " + dailyProduction);
    }

    public synchronized List<PartType> takeParts(int maxParts) {
        List<PartType> takenParts = new ArrayList<>();
        int partsToTake = Math.min(maxParts, dailyProduction.size());

        for (int i = 0; i < partsToTake; i++) {
            takenParts.add(dailyProduction.remove(0));
        }

        return takenParts;
    }
}
