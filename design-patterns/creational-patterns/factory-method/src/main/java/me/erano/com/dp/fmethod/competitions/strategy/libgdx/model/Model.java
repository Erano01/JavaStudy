package me.erano.com.dp.fmethod.competitions.strategy.libgdx.model;

import java.util.ArrayList;
import java.util.List;

import me.erano.com.dp.fmethod.competitions.strategy.libgdx.model.products.Texture;

// Context -> com.badlogic.gdx.graphics.g3d.Model
// Factory Method ile yapılsaydı: protected Texture loadTexture(String fileName)
// İki sorunu olurdu:
//   1. Sırf texture kaynağı değişsin diye FileModel, AssetModel alt sınıfları gerekirdi.
//   2. Texture'lar constructor'da yüklenir. AssetModel'in assetManager field'ı o anda henüz null olurdu.
// Strategy constructor'a parametre olarak geldiği için hazırdır.
public class Model {

    private final List<Texture> textures = new ArrayList<>();

    public Model(List<String> textureFiles) {
        this(textureFiles, new FileTextureProvider());
    }

    // Sadeleştirme: gerçekte ModelData alır (mesh, node, animasyon ...), burada sadece texture adları var
    public Model(List<String> textureFiles, TextureProvider textureProvider) {
        for (String fileName : textureFiles) {
            textures.add(textureProvider.load(fileName));
        }
    }

    public List<Texture> getTextures() {
        return textures;
    }
}
