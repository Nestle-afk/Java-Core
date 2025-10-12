package com.innowise.skynet.factions;

import com.innowise.skynet.factory.*;

import java.util.concurrent.CyclicBarrier;

public class WorldFaction extends Faction {
    public WorldFaction(Factory factory, CyclicBarrier dayBarrier) {
        super("World", factory, dayBarrier);
    }

}
