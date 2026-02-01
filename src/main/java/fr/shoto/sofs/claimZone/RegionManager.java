package fr.shoto.sofs.claimZone;

import org.bukkit.Bukkit;
import org.bukkit.Location;

public class RegionManager {

    public Location minLoc, maxLoc;
    public String name;

    /**
     * @class : Contiens des fonctions afin de créer des zones claim
     */

    public RegionManager(Location firstPoint, Location secondPoint, String name) {
        minLoc = new Location(firstPoint.getWorld(), min(firstPoint.getX(), secondPoint.getX()), min(firstPoint.getY(), secondPoint.getY()), min(firstPoint.getZ(), secondPoint.getZ()));
        maxLoc = new Location(firstPoint.getWorld(), max(firstPoint.getX(), secondPoint.getX()), max(firstPoint.getY(), secondPoint.getY()), max(firstPoint.getZ(), secondPoint.getZ()));
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public double min(double a, double b) {
        return a < b ? a : b;
    }

    public double max(double a, double b) {
        return a > b ? a : b;
    }

    public boolean isInArea(Location loc) {
        return (minLoc.getX() <= loc.getX() && minLoc.getY() <= loc.getY() && minLoc.getZ() <= loc.getZ() && maxLoc.getX() >= loc.getX() && maxLoc.getY() >= loc.getY() && maxLoc.getZ() >= loc.getZ());
    }

    public Location getMiddle() {
        double a, b;
        a = (maxLoc.getX() - minLoc.getX()) / 2D + minLoc.getX();
        b = (maxLoc.getZ() - minLoc.getZ()) / 2D + minLoc.getZ();

        return new Location(Bukkit.getWorld("world"), a, minLoc.getY(), b);
    }

   /* public List<Location> getArea() {
        List<Location> blocksLocation = new ArrayList<>();

        for (int x = minLoc.getBlockX(); x <= maxLoc.getBlockX(); x++) {
            for (int z = minLoc.getBlockZ(); z <= maxLoc.getBlockZ(); z++) {
                for (int y = minLoc.getBlockY(); y <= maxLoc.getBlockY(); y++)
                    blocksLocation.add(new Location(minLoc.getWorld(), x, y, z));
            }
        }
        return blocksLocation;
    }*/

    @Override
    public String toString() {
        return "RegionManager{" +
                "minLoc=" + minLoc +
                ", maxLoc=" + maxLoc +
                ", name='" + name + '\'' +
                '}';
    }
}