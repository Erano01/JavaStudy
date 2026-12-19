package me.erano.com.dp.afactory.competitions.factorymethod.paper.plugin;

// ConcreteProduct -> düz dünya
public class FlatChunkGenerator implements ChunkGenerator {

    @Override
    public void generateSurface(ChunkData chunkData) {
        chunkData.setRegion(0, 1, "BEDROCK");
        chunkData.setRegion(1, 2, "GRASS_BLOCK");
    }
}
