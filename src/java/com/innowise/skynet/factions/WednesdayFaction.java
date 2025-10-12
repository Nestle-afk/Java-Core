package com.innowise.skynet.factions;

import com.innowise.skynet.factory.Factory;

import java.util.concurrent.CyclicBarrier;

public class WednesdayFaction extends Faction {
    public WednesdayFaction(Factory factory, CyclicBarrier dayBarrier) {
        super("Wednesday", factory, dayBarrier);
    }
}
