package me.erano.com.dp.afactory.collaborations.prototype.jmonkeyengine;

import java.util.Map;

// Asset'lerin okunduğu kaynak -> gerçekte AssetLocator (klasör, zip, classpath) üzerinden okunur.
// Simülasyon: dosya adı -> dosya içeriği
public class AssetPack {

    private final String rootPath;
    private final Map<String, String> files;

    public AssetPack(String rootPath, Map<String, String> files) {
        this.rootPath = rootPath;
        this.files = files;
    }

    public String read(String name) {
        String content = files.get(name);
        if (content == null) {
            throw new IllegalArgumentException("Asset not found: " + rootPath + "/" + name);
        }
        System.out.println("[disk] loading " + rootPath + "/" + name);
        return content;
    }
}
