package me.erano.com.dp.afactory.competitions.factorymethod.paper.plugin;

// ConcreteCreator -> dünya üreticisi veren bir plugin
public class FlatWorldPlugin extends JavaPlugin {

    @Override
    public ChunkGenerator getDefaultWorldGenerator(String worldName) {
        return new FlatChunkGenerator();
    }
}
