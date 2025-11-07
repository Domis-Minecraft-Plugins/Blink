package dev.domi.blink.types;

import java.util.UUID;

import org.bukkit.Location;
import org.bukkit.World;

public class Waypoint {

    private final String name;
    private final Location loc;
    private final World world;
    private UUID owner;

    public Waypoint(String name, Location loc) {
        this.name = name;
        this.loc = loc;
        this.world = loc.getWorld();
    }

    public Waypoint(String name, Location loc, UUID owner) {
        this.name = name;
        this.loc = loc;
        this.world = loc.getWorld();
        this.owner = owner;
    }

    public String getName() {
        return name;
    }
    
    public Location getLocation() {
        return loc;
    }

    public World getWorld() {
        return world;
    }

    public UUID getOwner() {
        return owner;
    }
}
