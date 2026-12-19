package me.erano.com.dp.afactory.competitions.factorymethod.paper.plugin;

// Client -> org.bukkit.craftbukkit.CraftServer
// Hangi plugin'in dünya üreteceği gerçekte bukkit.yml'deki "generator" ayarından okunur.
public class CraftServer {

    public void createWorld(String worldName, JavaPlugin plugin) {
        ChunkGenerator generator = plugin.getDefaultWorldGenerator(worldName);
        if (generator == null) {
            generator = new VanillaChunkGenerator();
        }
        ChunkData chunkData = new ChunkData();
        generator.generateSurface(chunkData);
        System.out.println(worldName + " (" + generator.getClass().getSimpleName() + ") " + chunkData);
    }
}
