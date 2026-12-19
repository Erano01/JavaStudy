package me.erano.com.dp.afactory.competitions.factorymethod.paper.plugin;

// Creator -> org.bukkit.plugin.java.JavaPlugin
//
// Neden Abstract Factory değil: sunucu plugin'den tek bir product ister.
// Plugin'in asıl işi de nesne yaratmak değildir, bu sadece isteğe bağlı bir metodudur.
//
// Not: gerçekte getDefaultBiomeProvider() de vardır. İkisi birbirine uymak zorunda olan
// bir aile oluşturmadığı için iki ayrı Factory Method sayılır.
public abstract class JavaPlugin {

    // Factory Method. Abstract değildir: plugin'lerin çoğu dünya üretmez ve bunu override etmez.
    public ChunkGenerator getDefaultWorldGenerator(String worldName) {
        return null;
    }
}
