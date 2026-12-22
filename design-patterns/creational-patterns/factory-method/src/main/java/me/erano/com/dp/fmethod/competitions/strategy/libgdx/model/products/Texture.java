package me.erano.com.dp.fmethod.competitions.strategy.libgdx.model.products;

// Product -> com.badlogic.gdx.graphics.Texture
public class Texture {

    private final String fileName;

    // Sadeleştirme: gerçekte resmi okuyup ekran kartına yükler
    public Texture(String fileName) {
        this.fileName = fileName;
        System.out.println("  uploading " + fileName);
    }

    @Override
    public String toString() {
        return fileName;
    }
}
