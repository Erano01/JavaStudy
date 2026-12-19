package me.erano.com.dp.afactory.competitions.factorymethod.paper.plugin;

import java.util.ArrayList;
import java.util.List;

// org.bukkit.generator.ChunkGenerator.ChunkData -> dünyanın 16x16'lık parçasının blokları
// Sadeleştirme: sadece katmanlar tutulur.
public class ChunkData {

    private final List<String> layers = new ArrayList<>();

    public void setRegion(int yMin, int yMax, String material) {
        layers.add("y" + yMin + "-" + yMax + "=" + material);
    }

    @Override
    public String toString() {
        return layers.toString();
    }
}
