package me.erano.com.builder.step.sponge.shapedcrafting;

import java.util.List;
import java.util.Optional;

// org.spongepowered.api.item.recipe.crafting.ShapedCraftingRecipe (SpongeAPI, api-12)
// Minecraft'ta malzemelerin yeri önemli olan crafting tarifi.
// Sadeleştirme: gerçekte interface'tir, nesneyi Minecraft'ın kendi sınıfı sağlar.
//
// Step builder: her metot bir sonraki adımın arayüzünü döner, IDE sadece o anda anlamlı metotları önerir.
//
//              aisle() -> AisleStep -> where() -> AisleStep.ResultStep
//   Builder <                                                          > result() -> EndStep -> build()
//              rows()  -> RowsStep  -> row()   -> RowsStep.ResultStep
//
// Static nested builder'dan farkı: orada bütün metotlar aynı Builder'ı döner. Malzemesi yazılmamış bir
// desene result() verilebilirdi, burada derlenmez.
public final class ShapedCraftingRecipe {

    private final int width;
    private final int height;
    private final List<Ingredient> ingredients; // satır satır
    private final ItemStack result;
    private final String group;

    ShapedCraftingRecipe(int width, int height, List<Ingredient> ingredients, ItemStack result, String group) {
        this.width = width;
        this.height = height;
        this.ingredients = List.copyOf(ingredients);
        this.result = result;
        this.group = group;
    }

    // Gerçekte: Sponge.game().builderProvider().provide(Builder.class)
    public static Builder builder() {
        return new SpongeShapedCraftingRecipeBuilder();
    }

    public Ingredient ingredient(int x, int y) {
        if (x < 0 || x >= width || y < 0 || y >= height) {
            throw new IndexOutOfBoundsException("x: " + x + ", y: " + y);
        }
        return ingredients.get(y * width + x);
    }

    public int width() {
        return width;
    }

    public int height() {
        return height;
    }

    public ItemStack result() {
        return result;
    }

    public Optional<String> group() {
        return Optional.ofNullable(group);
    }

    // Sadeleştirme: gerçekte RecipeInput.Crafting ve ServerWorld alır. Burada grid tarifle aynı boyutta olmalıdır.
    public boolean isValid(ItemType[][] grid) {
        if (grid.length != height) {
            return false;
        }
        for (int y = 0; y < height; y++) {
            if (grid[y].length != width) {
                return false;
            }
            for (int x = 0; x < width; x++) {
                if (!ingredient(x, y).test(grid[y][x])) {
                    return false;
                }
            }
        }
        return true;
    }

    // Builder (ilk adım) -> ShapedCraftingRecipe.Builder
    // Sadeleştirme: reset(), remainingItems(), pack() ve sonucu hesaplayan result(Function, ...) yoktur.
    public interface Builder {

        AisleStep aisle(String... aisle);

        RowsStep rows();

        // Gerçekte ResourceKeyedBuilder'dan gelir. Adımı değil Builder'ı döner: zincirin ortasında çağrılırsa
        // adım bilgisi kaybolur. Bu yüzden Sponge'un kendi örneğinde build()'den hemen önce çağrılır.
        Builder key(String key);

        // Gerçekte AbstractBuilder'dan miras gelir ve tasarımın açığıdır: bütün adımlar Builder'dan türediği
        // için build() ilk adımda bile derlenir. Eksik tarif ancak çalışma anında yakalanır.
        // Bu açığın olmadığı örnek: step.cassandra.createtable
        RecipeRegistration build() throws IllegalStateException;

        // Step: desen verildi, harflerin karşılığı bekleniyor. result() burada yoktur.
        interface AisleStep extends Builder {

            // En az bir harf tanımlandı: yenisi eklenebilir veya sonuca geçilebilir
            interface ResultStep extends AisleStep, Builder.ResultStep {
            }

            AisleStep.ResultStep where(char symbol, Ingredient ingredient) throws IllegalArgumentException;
        }

        // Step: desen harflerle değil doğrudan malzemelerle, satır satır verilir
        interface RowsStep extends Builder {

            interface ResultStep extends RowsStep, Builder.ResultStep {
            }

            default RowsStep.ResultStep row(Ingredient... ingredients) {
                return row(0, ingredients);
            }

            // skip: soldan boş bırakılacak hücre sayısı
            RowsStep.ResultStep row(int skip, Ingredient... ingredients);
        }

        // Step: iki yol burada birleşir
        interface ResultStep extends Builder {

            EndStep result(ItemStack result);
        }

        // Step: zorunlu her şey verildi, kalanlar isteğe bağlı
        interface EndStep extends Builder {

            EndStep group(String name);
        }
    }
}
