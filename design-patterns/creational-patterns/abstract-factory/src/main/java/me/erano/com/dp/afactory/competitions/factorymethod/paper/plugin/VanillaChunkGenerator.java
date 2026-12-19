package me.erano.com.dp.afactory.competitions.factorymethod.paper.plugin;

// ConcreteProduct -> Minecraft'ın kendi dünyası
public class VanillaChunkGenerator implements ChunkGenerator {

    @Override
    public void generateSurface(ChunkData chunkData) {
        chunkData.setRegion(0, 60, "STONE");
        chunkData.setRegion(60, 64, "DIRT");
        chunkData.setRegion(64, 65, "GRASS_BLOCK");
    }
}
